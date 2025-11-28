package com.agshin.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MiniContext {

    private final Map<Class<?>, BeanDefinition> beans = new HashMap<>();

    public MiniContext(String basePackage) {
        List<Class<?>> components = AnnotationScanner.scan(basePackage);

        // create BeanDefinitions
        for (Class<?> clazz : components) {
            beans.put(clazz, new BeanDefinition(clazz));
        }

        // beans
        beans.values().forEach(b -> {
            try {
                Object instance = b.getBeanClass().getDeclaredConstructor().newInstance();
                b.setInstance(instance);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        // @Transactional
        beans.values().forEach(b -> {
            Object original = b.getInstance();
            Object proxied = ProxyFactory.createProxy(original);
            b.setInstance(proxied);
        });

        //@Autowired
        AutowiredInjector.inject(beans);
    }

    public <T> T getBean(Class<T> type) {
        return (T) beans.values().stream()
                .filter(b -> type.isAssignableFrom(b.getInstance().getClass()))
                .findFirst().orElseThrow()
                .getInstance();
    }
}

package com.agshin.core;

import com.agshin.annotations.Autowired;

import java.lang.reflect.Field;
import java.util.Map;

public class AutowiredInjector {

    public static void inject(Map<Class<?>, BeanDefinition> beans) {
        for (BeanDefinition def : beans.values()) {
            Object instance = def.getInstance();

            for (Field field : instance.getClass().getDeclaredFields()) {
                if (field.isAnnotationPresent(Autowired.class)) {
                    Object dependency = findBeanByType(beans, field.getType());
                    field.setAccessible(true);
                    try {
                        field.set(instance, dependency);
                    } catch (Exception e) {
                        throw new RuntimeException("Failed to inject " + field.getName());
                    }
                }
            }
        }
    }

    private static Object findBeanByType(Map<Class<?>, BeanDefinition> beans, Class<?> type) {
        return beans.values().stream()
                .filter(b -> type.isAssignableFrom(b.getInstance().getClass()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No bean found " + type))
                .getInstance();
    }
}

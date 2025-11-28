package com.agshin.core;


import java.lang.reflect.Proxy;

public class ProxyFactory {

    public static Object createProxy(Object target) {
        Class<?> clazz = target.getClass();

        return Proxy.newProxyInstance(
                clazz.getClassLoader(),
                clazz.getInterfaces().length > 0 ? clazz.getInterfaces() : new Class[]{clazz},
                new TransactionalInterceptor(target)
        );
    }
}

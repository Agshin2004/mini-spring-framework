package com.agshin.core;

import com.agshin.annotations.Transactional;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class TransactionalInterceptor implements InvocationHandler {

    private final Object target;

    public TransactionalInterceptor(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {

        Method targetMethod = target.getClass().getMethod(method.getName(), method.getParameterTypes());

        if (targetMethod.isAnnotationPresent(Transactional.class)) {
            System.out.println(">>> BEGIN TRANSACTION");
            try {
                Object result = targetMethod.invoke(target, args);
                System.out.println(">>> COMMIT");
                return result;
            } catch (Throwable t) {
                System.out.println(">>> ROLLBACK");
                throw t;
            }
        }

        return targetMethod.invoke(target, args);
    }
}

package com.agshin.core;

import com.agshin.annotations.Component;

import java.io.File;
import java.lang.annotation.Annotation;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AnnotationScanner {

    public static List<Class<?>> scan(String basePackage) {
        List<Class<?>> classes = new ArrayList<>();
        String path = basePackage.replace(".", "/");

        URL root = Thread.currentThread().getContextClassLoader().getResource(path);
        if (root == null) return classes;

        File directory = new File(root.getFile());
        for (File file : Objects.requireNonNull(directory.listFiles())) {
            if (file.getName().endsWith(".class")) {
                String className = basePackage + "." + file.getName().replace(".class", "");
                try {
                    Class<?> clazz = Class.forName(className);
                    for (Annotation a : clazz.getAnnotations()) {
                        if (a.annotationType().isAnnotationPresent(Component.class) ||
                                a.annotationType().equals(Component.class)) {
                            classes.add(clazz);
                        }
                    }
                } catch (Exception ignored) {}
            }
        }
        return classes;
    }
}

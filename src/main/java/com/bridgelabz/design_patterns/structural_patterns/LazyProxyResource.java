package com.bridgelabz.design_patterns.structural_patterns;

/**
 * Load a resource only on the first call and cache its content.
 * Use the supplied loader for later calls only when no cached content exists.
 */
public class LazyProxyResource {
    // Load a resource only on the first call and cache its content.
    public static String read(java.util.concurrent.atomic.AtomicReference<String> cache, java.util.function.Supplier<String> loader) {
        String content = cache.get(); if (content != null) return content; String loaded = loader.get();
                if (cache.compareAndSet(null, loaded)) return loaded;
                return cache.get();
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(read(new java.util.concurrent.atomic.AtomicReference<>(), () -> "report contents"));
    }
}

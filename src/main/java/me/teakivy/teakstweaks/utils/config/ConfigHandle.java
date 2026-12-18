package me.teakivy.teakstweaks.utils.config;

import java.util.Objects;

public final class ConfigHandle<T> {

    private volatile T value;

    ConfigHandle(T value) {
        this.value = Objects.requireNonNull(value);
    }

    public T get() {
        return value;
    }

    void update(T value) {
        this.value = Objects.requireNonNull(value);
    }
}
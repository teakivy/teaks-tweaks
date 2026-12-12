package me.teakivy.teakstweaks.utils.config.validation;

@FunctionalInterface
public interface ConfigValidator<T> {

    void validate(T value) throws IllegalArgumentException;

}
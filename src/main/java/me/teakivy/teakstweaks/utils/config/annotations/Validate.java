package me.teakivy.teakstweaks.utils.config.annotations;

import me.teakivy.teakstweaks.utils.config.validation.ConfigValidator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE, ElementType.RECORD_COMPONENT})
@Retention(RetentionPolicy.RUNTIME)
public @interface Validate {
    Class<? extends ConfigValidator<?>> value();
}

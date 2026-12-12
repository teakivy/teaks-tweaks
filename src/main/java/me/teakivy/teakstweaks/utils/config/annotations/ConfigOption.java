package me.teakivy.teakstweaks.utils.config.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

@Target(ElementType.RECORD_COMPONENT)
@Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface ConfigOption {
    String value();
    String key() default "";
}

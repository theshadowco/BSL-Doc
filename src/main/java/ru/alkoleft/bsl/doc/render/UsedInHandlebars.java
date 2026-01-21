package ru.alkoleft.bsl.doc.render;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Служебная аннотация для пометки методов и полей, которые используются в шаблонах
 */
@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.SOURCE)
public @interface UsedInHandlebars {
  /**
   * Имя шаблона, где используется
   */
  String value();
}

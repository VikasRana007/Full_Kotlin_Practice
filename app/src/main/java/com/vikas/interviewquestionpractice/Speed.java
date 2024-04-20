package com.vikas.interviewquestionpractice;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Speed {
    public enum Value {LOW, MEDIUM, HIGH}
    Value priority() default Value.LOW;
    String author() default "Vikas Rana";
    int completion() default 0;
}

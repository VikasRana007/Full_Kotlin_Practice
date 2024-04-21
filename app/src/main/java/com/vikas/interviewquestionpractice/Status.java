package com.vikas.interviewquestionpractice;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Status {
    public enum Category {POOR, MIDDLE, RICH}
    Category category() default Category.MIDDLE;
    String author() default "Vikas Rana";
    int completion() default 0;
}

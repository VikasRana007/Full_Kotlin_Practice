package com.vikas.interviewquestionpractice;

public class CustomAnnotation {

    @Speed(priority = Speed.Value.MEDIUM, author = "Vikas Rana", completion = 0)
    public void methodOne() {
        //no code
    }

    @Speed(priority = Speed.Value.HIGH, author = "Vikas Rana", completion = 100)
    public void methodTwo() {
        //no code
    }
}

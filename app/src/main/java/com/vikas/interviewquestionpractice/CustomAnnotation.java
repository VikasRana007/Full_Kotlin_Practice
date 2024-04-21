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


    @Status(category = Status.Category.MIDDLE, author = "Vikas Rana", completion = 10)
    public void methodThree(){
        // no code
    }


    @Status(category = Status.Category.RICH , author = "Vikas" , completion = 100)
    public void methodFour(){
        // no code
    }

}

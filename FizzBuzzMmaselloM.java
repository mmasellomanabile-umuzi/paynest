package com.paynestsystem.lecture.fizzbuzz;

/*
*Learner: Mmasello Manabile
*Date: 20/04/2026
*Umuzi
  */

//Task 1:
public class FizzBuzz {

    public String convert(int number) {

        if (number % 3 == 0 && number % 5 == 0) {
            return "FizzBuzz";
        }

        if (number % 3 == 0) {
            return "Fizz";
        }

        if (number % 5 == 0) {
            return "Buzz";
        }

        return String.valueOf(number);
    }

}

//bonus task a little too tough
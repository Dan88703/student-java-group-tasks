package com.classroom.tasks;

public class Task3NumberPatternAnalyzer  {

    public static int sumFromOneTo(int number) {
        int  sum = 0;
        if (number >= 0) {
            for (int i = 0; i <= number; i++) {
                sum += i;
            }
        } else {
            for (int i = 1; i >= number; i--) {
                sum += i;
            }
        }
        return sum;
    }

    public static boolean isEven(int number) {
        if(number % 2 == 0)return true;
        return false;
    }

    public static String positiveNegativeOrZero(int number) {
       if(number < 0)return "negative";
       if(number > 0)return "positive";
       return "zero";
    }
}

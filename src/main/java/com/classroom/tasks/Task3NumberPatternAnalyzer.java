package com.classroom.tasks;

public class Task3NumberPatternAnalyzer  {

    public static int sumFromOneTo(int number) {
        int sum = 0;
        int limit = Math.abs(number);
        for (int i = 1; i <= limit; i++) {
            sum += i;
        }
        return number < 0 ? -sum : sum;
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

package com.cognizant.javaapp302.main;

import com.cognizant.javaapp302.operation.PowerOfNumber;

public class App {
    public static void main(String[] args) {
        PowerOfNumber power = new PowerOfNumber();

        System.out.println(power.definePowerOfNumber());

        int[][] testCases = {
            {2, 1}, {2, 2}, {2, 5}, {2, 10},
            {-10, 2}, {10, -2}, {-10, -2},
            {10, 0}, {0, 2}, {0, 0}
        };

        for (int[] test : testCases) {
            int base = test[0];
            int exponent = test[1];
            int result = power.calculatePower(base, exponent);
            System.out.println("Input: " + base + " and " + exponent + " → Output: " + result);
        }
    }
}

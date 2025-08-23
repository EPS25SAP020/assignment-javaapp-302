package com.cognizant.javaapp302.operation;

public class PowerOfNumber {

    public String definePowerOfNumber() {
        return "Power of a number refers to the result of multiplying that number by itself a certain number of times.";
    }

    public int calculatePower(int num1, int num2) {
        if (num1 < 0 || num2 < 0) {
            return -1;
        } else if (num1 == 0 || num2 == 0) {
            return -2;
        }

        int powered = 1;
        for (int i = 0; i < num2; i++) {
            powered *= num1;
        }
        return powered;
    }
}

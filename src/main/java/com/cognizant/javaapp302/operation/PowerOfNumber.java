package com.cognizant.javaapp302.operation;

public class PowerOfNumber {

    public String definePowerOfNumber() {
        return "Power of a number refers to the result of multiplying the number by itself a certain number of times, defined by the exponent.";
    }

    public int calculatePower(int base, int exponent) {
        if (base < 0 || exponent < 0) {
            return -1;
        }
        if (base == 0 || exponent == 0) {
            return -2;
        }

        int result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;

            // Check for overflow
            if (result < 0) {
                return -1;
            }
        }

        return result;
    }
}

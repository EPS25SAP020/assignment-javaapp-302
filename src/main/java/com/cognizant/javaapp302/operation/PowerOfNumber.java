
package com.cognizant.javaapp302.operation;

public class PowerOfNumber {

    public String definePowerOfNumber() {
        return "Power of a number is the result of multiplying the number by itself exponent times.";
    }

    public static int calculatePower(int base, int exponent) {
       
        if (base < 0 || exponent < 0) {
            return -1;
        }
        if (base == 0 || exponent == 0) {
            return -2;
        }

        int result = 1;
        for (int i = 0; i < exponent; i++) {
            
            if (result > Integer.MAX_VALUE / base) {
                return -1; 
            }
            result *= base;
        }
        return result;
    }
}

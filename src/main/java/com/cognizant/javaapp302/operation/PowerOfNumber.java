package com.cognizant.javaapp302.operation;

public class PowerOfNumber {
	public String definePowerOfNumber() {
        return "Power of a number is a mathematical operation expressed as b^e, involving two numbers, the base (b) and the exponent (e). The power of a number is a mathematical notation for repeated multiplication.";
    }
    public int calculatePower(int base, int exponent) {
        if (base < 0 || exponent < 0) {
            return -1;
        }

        if (base == 0 || exponent == 0) {
            return -2;
        }
        long result = 1; 

        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return (int) result;
    }
	

}
	
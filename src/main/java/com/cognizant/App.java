package com.cognizant;

import com.cognizant.javaapp302.operation.PowerOfNumber;

public class App {
	public static void main(String[] args) {
		PowerOfNumber powerCalculator = new PowerOfNumber();

        System.out.println("Result of 2^1: " + powerCalculator.calculatePower(2, 1));
        System.out.println("Result of 2^2: " + powerCalculator.calculatePower(2, 2));
        System.out.println("Result of 2^5: " + powerCalculator.calculatePower(2, 5));
        System.out.println("Result of 2^10: " + powerCalculator.calculatePower(2, 10));
        System.out.println("Result of -10^2: " + powerCalculator.calculatePower(-10, 2));
        System.out.println("Result of 10^-2: " + powerCalculator.calculatePower(10, -2));
        System.out.println("Result of -10^-2: " + powerCalculator.calculatePower(-10, -2));
        System.out.println("Result of 10^0: " + powerCalculator.calculatePower(10, 0));
        System.out.println("Result of 0^2: " + powerCalculator.calculatePower(0, 2));
        System.out.println("Result of 0^0: " + powerCalculator.calculatePower(0, 0));
		
		
	}
}
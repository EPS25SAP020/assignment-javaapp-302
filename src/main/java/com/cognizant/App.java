package com.cognizant;

import com.cognizant.javaapp302.operation.PowerOfNumber;

public class App {
	public static void main(String[] args) {
		PowerOfNumber powerOfNumber = new PowerOfNumber();

		System.out.println("Definition: " + powerOfNumber.definePowerOfNumber());

		
		System.out.println("Input: 2, 1 → Output: " + powerOfNumber.calculatePower(2, 1));
		System.out.println("Input: 2, 2 → Output: " + powerOfNumber.calculatePower(2, 2));
		System.out.println("Input: 2, 5 → Output: " + powerOfNumber.calculatePower(2, 5));
		System.out.println("Input: 2, 10 → Output: " + powerOfNumber.calculatePower(2, 10));
		System.out.println("Input: -10, 2 → Output: " + powerOfNumber.calculatePower(-10, 2));
		System.out.println("Input: 10, -2 → Output: " + powerOfNumber.calculatePower(10, -2));
		System.out.println("Input: -10, -2 → Output: " + powerOfNumber.calculatePower(-10, -2));
		System.out.println("Input: 10, 0 → Output: " + powerOfNumber.calculatePower(10, 0));
		System.out.println("Input: 0, 2 → Output: " + powerOfNumber.calculatePower(0, 2));
		System.out.println("Input: 0, 0 → Output: " + powerOfNumber.calculatePower(0, 0));

	}
}
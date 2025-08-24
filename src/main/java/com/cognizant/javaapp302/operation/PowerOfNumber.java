package com.cognizant.javaapp302.operation;

public class PowerOfNumber {
	public String definePowerOfNumber(String n) {
		return "The power (or exponent) of a number says how many times to use the number in a multiplication.";
	}
	public double calculatePower(int num1, int num2) {
		if(num1 == 0 || num2 == 0) {
			return -2;
		}
		else if(num1 < 0 || num2 < 0) {
			return -1;
		}
		double result = Math.pow(num1, num2);
		return result;
	}
	public static void main(String[] args) {
		PowerOfNumber obj = new PowerOfNumber();
		System.out.println(obj.calculatePower(2, 1));
	}

}

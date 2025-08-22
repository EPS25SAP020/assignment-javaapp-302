package com.cognizant.javaapp302.operation;

public class PowerOfNumber {
	public String definePowerOfNumber() {
		return "The power of a number refers to the result of multiplying that number by itself a certain number of times.";
	}
	
	public int calculatePower(int num, int power) {
		if(num < 0 || power < 0) {
			return -1;
		}
		
		if(num == 0 || power == 0) {
			return -2;
		}
		
		int result = 1;
		
		for(int i = 0; i < power; i++) {
			result *= num;
		}
		
		return result;
	}
}

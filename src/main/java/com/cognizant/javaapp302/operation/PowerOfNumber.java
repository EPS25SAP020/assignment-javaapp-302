package com.cognizant.javaapp302.operation;

public class PowerOfNumber {
	public String definePowerOfNumber(){
		return "The power of a number refers to how many times a number is multiplied by itself";
	}
	public int calculatePower(int num1, int num2) {
		if (num1 <0 || num2 <0) {
			return -1;
		}
		else if (num1 == 0 || num2 == 0) {
			return -2;
		}

		return (int) Math.pow(num1, num2);
		
	}

}

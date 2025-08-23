package com.cognizant.javaapp302.operation;

public class PowerOfNumber {
     public String definePowerOfNumber() {
    	 return "The power of a number is the result of multiplying a base number by itself a certain number of times, indicated by an exponent. ";
     }
     public int calculatePower(int base , int exponent) {
    	 if(base <0 || exponent < 0) {
    		 return -1;
    	 }
    	 else if (base == 0 || exponent == 0) {
    		 return -2;
    	 }
    	 int power = 1;
    	 for (int i =0 ; i < exponent; i++) {
    		 power = power * base;
    	 }
    	 return power;
     }
}

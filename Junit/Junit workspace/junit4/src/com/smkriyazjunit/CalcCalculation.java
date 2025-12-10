package com.smkriyazjunit;

public class CalcCalculation {

	public static String reverseString(String str) {

		String normalString = str;
		System.out.println(normalString.length());
		String reversedString = "";

		for (int i = normalString.length() - 1; i >= 0; i--) {
			
			reversedString += str.charAt(i);
		}
		
		return reversedString;
		

	}
	
	public static void main(String[]args) {
		
		 String reverseText= reverseString("smkriyaz");
		 System.out.println(reverseText);
	}
}

package junitLearning.calculation;

public class ReverseString2 {
	
	
	public static void main(String[]args) {
		ReverseString2 obj = new ReverseString2();
		String value=  obj.stringreverse("12");
		System.out.println(value);
	}
	
	
	
	public  String stringreverse(String names) {

		String name = names;
		String reversed = "";

		for (int i = name.length() - 1; i >= 0; i--) {
			reversed += name.charAt(i);
		}
		
		return reversed;
	
	}
	}


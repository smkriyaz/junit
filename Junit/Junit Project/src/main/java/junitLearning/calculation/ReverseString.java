package junitLearning.calculation;

public class ReverseString {

	public static void main(String[] args) {

		String name = "Hasan7";
		char[] namesArray = name.toCharArray();
		char[] ReversedArray = new char[namesArray.length];

		int counter = namesArray.length - 1;

		for (int i = 0; i < namesArray.length; i++) {
			char temp = namesArray[i];
			ReversedArray[counter] = temp;
			counter--;

		}
		String reversedtext = "";
		for (int i = 0; i < ReversedArray.length; i++) {

			reversedtext = reversedtext+ReversedArray[i];
			
		}
		System.out.println(reversedtext);
		

	}

}

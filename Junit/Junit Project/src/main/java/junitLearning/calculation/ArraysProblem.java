package junitLearning.calculation;

public class ArraysProblem {

	public static void main(String[] args) {

		int[] values = { 10, 20, 30, 40 };

		ArraysProblem prob = new ArraysProblem();

		prob.arraysCheck(values);

	}

	public int[] arraysCheck(int[] arr) {

		for (int value : arr) {
			System.out.println(value);
		}
		return arr;
	}

}

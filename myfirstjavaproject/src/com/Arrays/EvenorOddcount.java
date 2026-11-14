package com.Arrays;

public class EvenorOddcount {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 45, 6, 7, 8, 9, 43, 67, 89, 98 };
		int even = 0;
		int odd = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				even++;
			} else {
				odd++;
			}
		}
		System.out.println(even);
		System.out.println(odd);

	}

}

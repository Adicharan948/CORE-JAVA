package com.Arrays;

public class Posandnegcount {

	public static void main(String[] args) {
		
		int[]arr= {1,2,3,45,6,7,8,9,46,36,8,63,-5,-45,8,-23};
		int pos=0;
		int neg=0;
		
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>0) {
				pos++;
			}else {
				neg++;
			}
		}
		System.out.println(pos);
		System.out.println(neg);

	}

}

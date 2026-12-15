package com.Arrays;

public class Maxsumofsubarray {

	public static void main(String[] args) {
		
		
		int sum=0;
		int maxsum=0;
		
		int []arr= {1,2,3,4,5,6,7,8,9,2};
		int k=3;
		for(int i=0;i<arr.length-k;i++) {
			for(int j=1;j<arr.length-k;i++) {
				
				if(sum>maxsum) {
					sum=maxsum;
				}
				
				System.out.println(maxsum);
				
			}
			
		}

	}

}

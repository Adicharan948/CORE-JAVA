package com.Arrays;

//write java program to find second largest distinct element in array
//eg: arr={2,7,13,9,8,13}
//output : distinct second element is 9

public class Seconddistinctmax {

	public static void main(String[] args) {
		
		int[]arr= {1,2,3,4,5,6,7,4,5,6,8,4,4,9};
		int max = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				second=max;
				max=arr[i];
			}
			else if(arr[i] < second && arr[i]!= max) {
				second =arr[i];
			}
		}
		
		System.out.println(max);
		System.out.println(second);

	}

}


//second max

//package com.Arrays;
//
//public class Secondmax {
//
//    public static void main(String[] args) {
//
//        int[] arr = {2, 7, 13, 9, 8, 13};
//
//        int max = Integer.MIN_VALUE;
//        int second = Integer.MIN_VALUE;
//
//        for (int i = 0; i < arr.length; i++) {
//
//            if (arr[i] >= max) {
//                second = max;
//                max = arr[i];
//            }
//            else if (arr[i] > second) {
//                second = arr[i];
//            }
//        }
//
//        System.out.println("Maximum: " + max);
//        System.out.println("Second Maximum: " + second);
//    }
//}

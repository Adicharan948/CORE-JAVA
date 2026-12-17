package com.collections.List;

import java.util.*;

public class MAXINLIST {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(10, 25, 5, 40, 15));

//        int largest = list.get(0);
//        for (int num : list) {
//            if (num > largest) {
//                largest = num;
//            }
//        }
//        System.out.println("Largest: " + largest); // 40
        
        
        //sorting
        for(int i=0;i<list.size();i++) {
        	for(int j=i+1;j<list.size();j++) {
        		if(list.get(i)>list.get(j)) {
        			int temp=list.get(i);
        			list.set(i,list.get(j));
        			list.set(j,temp);
        		}
        	}
        	
        }
        System.out.println(list);
        
        //max
        int max=Integer.MIN_VALUE;
        for(int i=0;i<list.size();i++) {
        	if(list.get(i)>max) {
        		max=list.get(i);
        	}
        }
        System.out.println(max);
   }
}
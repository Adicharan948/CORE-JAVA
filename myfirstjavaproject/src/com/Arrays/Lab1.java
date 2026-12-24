
package com.Arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Lab1 {

    public static void main(String[] args) {

        String[] arr = {"eat","tea","tan","ate","nat","bat"};

        List<List<String>> list = new ArrayList<>();

        boolean[] arr1 = new boolean[arr.length];

        for(int i = 0; i < arr.length; i++) {

            if(arr1[i]) {
                continue;
            }

            List<String> k = new ArrayList<>();

            k.add(arr[i]);

            for(int j = i + 1; j < arr.length; j++) {

                if(!arr1[j] && isAnagram(arr[i], arr[j])) {

                    k.add(arr[j]);

                    arr1[j] = true;
                }
            }

            list.add(k);
        }

        System.out.println(list);
    }

    private static boolean isAnagram(String s1, String s2) {

        if(s1.length() != s2.length()) {
            return false;
        }

        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();

        Arrays.sort(c1);
        Arrays.sort(c2);

        return Arrays.equals(c1, c2);
    }
}

//Time complexity: Approximately \(O(n^2 \times k\log k)\), 
//where n is the number of strings and k is the maximum string length.


//Given an array of strings, group the anagrams together.
//Input: ["eat","tea","tan","ate","nat","bat"]
//Output: [["eat","tea","ate"],["tan","nat"],["bat"]]
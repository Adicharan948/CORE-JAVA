package com.collections.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Test8 {

    public static void main(String[] args) {

        // Array
        String[] names = {"sai", "ram", "bani", "nani", "vamsi"};

        // Convert Array to Collection
        Collection<String> list = new ArrayList<>();

        Collections.addAll(list, names);

        // Display Collection
        for (String name : list) {
            System.out.println(name);
        }
    }
}
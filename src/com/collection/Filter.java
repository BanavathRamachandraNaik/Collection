package com.collection;
import java.util.Arrays;

interface Filter {
    String apply(String s);
}
class Main {

    public static String[] filter(String[] arr, Filter f) {

        String[] result = new String[arr.length];

        for (int i = 0; i < arr.length; i++) {
            result[i] = f.apply(arr[i]);
        }

        return result;
    }

    public static void main(String[] args) {

        String[] names = {"java", "python", "spring"};

        Filter upper = new Filter() {

            public String apply(String s) {
                return s.toUpperCase();
            }
        };

        String[] output = filter(names, upper);

        System.out.println(Arrays.toString(output));
    }
}
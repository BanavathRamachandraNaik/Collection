package com.collection;
import java.util.HashMap;
import java.util.Map;

public class Main1 {

    public static <T> Map<T, Integer> countElements(T[] arr) {

        Map<T, Integer> map = new HashMap<>();

        for (T element : arr) {

            if (map.containsKey(element)) {
                map.put(element, map.get(element) + 1);
            } else {
                map.put(element, 1);
            }
        }

        return map;
    }

    public static void main(String[] args) {

        String[] arr = {"Java", "Python", "Java", "Spring", "Python"};

        Map<String, Integer> result = countElements(arr);

        System.out.println(result);
    }
}
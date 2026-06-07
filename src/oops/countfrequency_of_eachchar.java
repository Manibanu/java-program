package oops;

import java.util.HashMap;

public class countfrequency_of_eachchar {
    public static void main(String[] args) {
        String s = "interview";
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        System.out.println(map);
    }
}
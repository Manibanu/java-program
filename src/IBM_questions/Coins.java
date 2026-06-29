package IBM_questions;

import java.util.*;

public class Coins {

    public static int add(int x) {
        int sum = 0;

        while (x > 0) {
            sum += x % 10;
            x /= 10;
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();

        int max = 0;

        for (int i = 0; i < n; i++) {

            int num = sc.nextInt();

            int digitSum = add(num);

            int freq = map.getOrDefault(digitSum, 0) + 1;

            map.put(digitSum, freq);

            max = Math.max(max, freq);
        }

        System.out.println(max);

        sc.close();
    }
}
public class Day02 {

    public static void main(String[] args) {

        System.out.println(profit(new int[]{100, 180, 260, 310, 40, 535, 695}));

    }

    public static int profit(int arr[]) {

        int buy = arr[0];
        int profit = 0;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < arr[i - 1]) {

                profit += (arr[i - 1] - buy);

                buy = arr[i];
            }
        }

        profit += (arr[arr.length - 1] - buy);

        return profit;
    }
}


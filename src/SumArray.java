public class SumArray {
    public static void main(String[] args) {
        int arr[][]= {
                {1, 2, 6},
                {5, 8, 7},
                {3, 4, 9}
        };
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            for(int j=0;j<arr[i].length;j++){
                sum+=arr[i][j];
        }
        }
        System.out.println(sum);
    }
}
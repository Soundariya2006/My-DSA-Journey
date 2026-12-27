import java.util.*;

public class sum_arr {

    public static int sum(int[] nums) {
        int total = 0;

        for (int i = 0; i < nums.length; i++) {
            total = total + nums[i];
        }

        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = sum(arr);

        System.out.println("Sum of Array: " + result);

        sc.close();
    }
}

import java.util.*;

public class min_arr {
    public static int min(int[] nums){
        int mini=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]<mini){
                mini=nums[i];
            }
             
        }
        return mini;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int res = min(arr);
        System.out.print("Min_Element: " + res);
        sc.close();
    }   
}
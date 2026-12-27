import java.util.*;

public class max_arr {
    public static int max(int[] nums){
        int maxi=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>maxi){
                maxi=nums[i];
            }
             
        }
        return maxi;
       

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int res = max(arr);
        System.out.print("Max_Element: " + res);
        sc.close();
    }
    
    
}
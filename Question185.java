// First Missing Positive

import java.util.HashSet;
import java.util.Scanner;

public class Question185 {

    public static int firstMissingPositive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int x : nums){
            set.add(x);
        }
        int i = 1;
        while(set.contains(i)){
            i++;
        }
        return i;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }
        int ans = firstMissingPositive(nums);
        System.out.println(ans);
        sc.close();
    }
}

// 90. Subsets II

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class Question176 {

    public static HashSet<List<Integer>> set = new HashSet<>();

    public static void solve(ArrayList<Integer> ip, ArrayList<Integer> op){
        // Base Condition
        if(ip.size() == 0){
            set.add(new ArrayList<>(op));
            return;
        }
        ArrayList<Integer> op1 = new ArrayList<>(op);
        ArrayList<Integer> op2 = new ArrayList<>(op);

        int val = ip.get(0);
        ArrayList<Integer> newIp = new ArrayList<>(ip);
        newIp.remove(0);

        op1.add(val);
        solve(newIp, op1);
        solve(newIp, op2);
    }

    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        // To handle unordered array and handle duplicates
        Arrays.sort(nums);
        ArrayList<Integer> ip = new ArrayList<>();
        for(int x : nums){
            ip.add(x);
        }
        ArrayList<Integer> op = new ArrayList<>();
        solve(ip, op);
        return new ArrayList<>(set);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }
        List<List<Integer>> ans = subsetsWithDup(nums);
        System.out.println(ans);
        sc.close();
    }
}

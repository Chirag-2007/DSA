// 78. Subsets

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Question175 {

    public static List<List<Integer>> ans = new ArrayList<>();

    public static void solve(ArrayList<Integer> ip, ArrayList<Integer> op){
        // Base Condition
        if(ip.size() == 0){
            ans.add(op);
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

    public static List<List<Integer>> subsets(int[] nums) {
        ArrayList<Integer> ip = new ArrayList<>();
        for(int x : nums){
            ip.add(x);
        }
        ArrayList<Integer> op = new ArrayList<>();
        solve(ip, op);
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        List<List<Integer>> ans = subsets(nums);
        System.out.println(ans);
        sc.close();
    }
}

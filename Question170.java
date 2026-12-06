// 1823. Find the Winner of the Circular Game

import java.util.ArrayList;
import java.util.Scanner;

public class Question170 {

    public static int solve(ArrayList<Integer> arr, int k, int idx){
        // Base Condition
        if(arr.size() == 1){
            return arr.get(0);
        }
        // Hypothesis
        idx = (idx + k) % arr.size();
        arr.remove(idx);
        return solve(arr, k, idx);
    }

    public static int findTheWinner(int n, int k) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = 0; i < n; i++){
            arr.add(i + 1);
        }
        k = k - 1;
        int idx = 0;
        int ans = solve(arr, k, idx);
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int ans = findTheWinner(n, k);
        System.out.println(ans);
        sc.close();
    }
}

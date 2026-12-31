// 390. Elimination Game

import java.util.Scanner;

public class Question195 {

    public static int solve(int n, int head, int step, boolean left){
        // Base condition
        if(n == 1){
            return head;
        }
        // Update head
        if(left || n % 2 == 1){
            head = head + step;
        }
        // Update remaining elements
        n = n / 2;
        // Double the difference
        step = step * 2;
        // Change direction
        left = !left;

        return solve(n, head, step, left);
    }

    public static int lastRemaining(int n) {
        return solve(n, 1, 1, true);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = lastRemaining(n);
        System.out.println(ans);
        sc.close();
    }
}

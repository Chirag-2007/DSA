// Generate all Balanced Parentheses

import java.util.ArrayList;
import java.util.Scanner;

public class Question165 {

    public static void solve(int open, int close, StringBuilder op, ArrayList<String> arr){
        // Base Condition
        if(open == 0 && close == 0){
            arr.add(op.toString());
            return;
        }
        if(open != 0){
            StringBuilder op1 = new StringBuilder(op);
            op1.append("(");

            // Smaller Input
            solve(open - 1, close, op1, arr);
        }
        if(close > open){
            StringBuilder op2 = new StringBuilder(op);
            op2.append(")");

            solve(open, close - 1, op2, arr);
        }
    }

    public static ArrayList<String> generateParentheses(int n){
        ArrayList<String> arr = new ArrayList<>();
        int close = n;
        int open = n;
        StringBuilder op = new StringBuilder("");
        solve(open, close, op, arr);
        return arr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> arr = generateParentheses(n);
        System.out.println(arr);
        sc.close();
    }
}

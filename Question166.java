// Print N-bit binary numbers having more 1’s than 0’s for any prefix

import java.util.ArrayList;
import java.util.Scanner;

public class Question166 {

    public static void solve(int one, int zero, int n, StringBuilder op, ArrayList<String> arr){
        // Base Condition
        if(n == 0){
            arr.add(op.toString());
            return;
        }
        StringBuilder op1 = new StringBuilder(op);
        op1.append("1");
        solve(one + 1, zero, n - 1, op1, arr);
        if(one > zero){
            StringBuilder op2 = new StringBuilder(op);
            op2.append("0");
            solve(one, zero + 1, n - 1, op2, arr);
        }
    }

    public static ArrayList<String> prefixBinaryNumber(int n){
        ArrayList<String> arr = new ArrayList<>();
        int one = 0;
        int zero = 0;
        StringBuilder op = new StringBuilder("");
        solve(one, zero, n, op, arr);
        return arr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> arr = prefixBinaryNumber(n);
        System.out.println(arr);
        sc.close();
    }
}

// 50. Pow(x, n)

import java.util.Scanner;

public class Question172 {

    public static double solve(double x, long n){
        // Edge Case
        if(n == 0) return 1.0;
        if(n < 0){
            return 1.0 / solve(x, -n);
        }
        // Base Condition
        if(n == 1){
            return x;
        }
        double half = solve(x, n / 2);
        if(n % 2 == 0){
            return half * half;
        }
        else{
            return x * half * half;
        }
    }

    public static double myPow(double x, int n) {
        long power = n;
        return solve(x, power);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x = sc.nextDouble();
        int n = sc.nextInt();
        double ans = myPow(x, n);
        System.out.println(ans);
        sc.close();
    }
}

// 1922. Count Good Numbers

import java.util.Scanner;

public class Question179 {

    public static final long MOD = 1000000007;

    public static long power(long x, long n){
        // Base Condition
        if(n == 0){
            return 1;
        }
        long half = power(x, n / 2);

        if(n % 2 == 0){
            return (half * half) % MOD;
        }
        return (x * half * half) % MOD;
    }

    public static int countGoodNumbers(long n) {
        long even = (n + 1) / 2;
        long odd = n / 2;

        long a = power(5, even);
        long b = power(4, odd);

        return (int)((a * b) % MOD);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        int ans = countGoodNumbers(n);
        System.out.println(ans);
        sc.close();
    }
}

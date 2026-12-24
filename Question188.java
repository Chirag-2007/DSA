// 326. Power of Three

import java.util.Scanner;

public class Question188 {

    public static boolean isPowerOfThree(int n) {
        if(n <= 0) return false;
        if(n == 1) return true;
        if(n % 3 == 0){
            return isPowerOfThree(n / 3);
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean ans = isPowerOfThree(n);
        System.out.println(ans);
        sc.close();
    }
}

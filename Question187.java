// 342. Power of Four

import java.util.Scanner;

public class Question187 {

    public static boolean isPowerOfFour(int n) {
        if(n <= 0) return false;
        if(n == 1) return true;
        if(n % 4 == 0){
            return isPowerOfFour(n / 4);
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean ans = isPowerOfFour(n);
        System.out.println(ans);
        sc.close();
    }
}

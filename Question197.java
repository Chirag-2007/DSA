// 1025. Divisor Game

import java.util.Scanner;

public class Question197 {

    public static boolean divisorGame(int n) {
        if(n % 2 == 0) return true;
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean ans = divisorGame(n);
        System.out.println(ans);
        sc.close();
    }
}

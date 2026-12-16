// 258. Add Digits

import java.util.Scanner;

public class Question180 {

    public static int sumDigits(int n){
        if(n == 0){
            return 0;
        }
        return (n % 10) + sumDigits(n / 10);
    }

    public static int addDigit(int num) {
        if(num <= 9){
            return num;
        }
        num = sumDigits(num);
        return addDigit(num);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int ans = addDigit(num);
        System.out.println(ans);
        sc.close();
    }
}

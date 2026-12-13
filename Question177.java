// 1844. Replace All Digits with Characters

import java.util.Scanner;

public class Question177 {

    public static String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder("");
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            if(i % 2 == 0){
                sb.append(ch);
            }
            else{
                char alpha = s.charAt(i - 1);
                // Important Step
                int digit = ch - '0';
                char ch1 = (char)((int)alpha + digit);
                sb.append(ch1);
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String ans = replaceDigits(s);
        System.out.println(ans);
        sc.close();
    }
}

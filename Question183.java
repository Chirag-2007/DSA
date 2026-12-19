// 1961. Check If String Is a Prefix of Array

import java.util.Scanner;

public class Question183 {

    public static boolean isPrefixString(String s, String[] words) {
        int index = 0;
        for(String str : words){
            if(index + str.length() > s.length()){
                return false;
            }
            if(!s.startsWith(str, index)){
                return false;
            }
            index += str.length();
            if(index == s.length()){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n = sc.nextInt();
        String[] words = new String[n];
        for(int i = 0; i < n; i++){
            words[i] = sc.nextLine();
        }
        boolean ans = isPrefixString(s, words);
        System.out.println(ans);
        sc.close();
    }
}

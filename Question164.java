// Letter Case Permutation

import java.util.ArrayList;
import java.util.Scanner;

public class Question164 {

    static ArrayList<String> ans = new ArrayList<>();

    public static void solve(StringBuilder ip, StringBuilder op){
        // Base Condition
        if(ip.length() == 0){
            ans.add(op.toString());
            return;
        }

        char ch = ip.charAt(0);
        StringBuilder newIp = new StringBuilder(ip);
        newIp.deleteCharAt(0);

        if(Character.isAlphabetic(ch)){
            StringBuilder op1 = new StringBuilder(op);
            StringBuilder op2 = new StringBuilder(op);

            op1.append(Character.toLowerCase(ch));
            op2.append(Character.toUpperCase(ch));

            solve(newIp, op1);
            solve(newIp, op2);
        }
        else{
            StringBuilder op1 = new StringBuilder(op);
            op1.append(ch);

            solve(newIp, op1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        StringBuilder ip = new StringBuilder(s);
        StringBuilder op = new StringBuilder("");
        solve(ip, op);
        System.out.println(ans);
        sc.close();
    }
}

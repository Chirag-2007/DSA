// Permutation with Case Change

import java.util.Scanner;

public class Question163 {

    public static void solve(StringBuilder ip, StringBuilder op){
        // Base Condition
        if(ip.length() == 0){
            System.out.println(op);
            return;
        }

        StringBuilder op1 = new StringBuilder(op);
        StringBuilder op2 = new StringBuilder(op);

        char ch = ip.charAt(0);
        StringBuilder newIp = new StringBuilder(ip);
        newIp.deleteCharAt(0);

        // Case Change
        char ch1 = Character.toUpperCase(ch);
        op1.append(ch1);

        // No Case Change
        op2.append(ch);
        
        solve(newIp, op1);
        solve(newIp, op2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        StringBuilder ip = new StringBuilder(s); // we have assumed only lower case string input
        StringBuilder op = new StringBuilder("");
        solve(ip, op);
        sc.close();
    }
}

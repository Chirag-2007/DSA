// ArrayList Sorting

import java.util.ArrayList;
import java.util.Scanner;

public class Question193 {

    public static ArrayList<Integer> sortList(ArrayList<Integer> list) {
        int n = list.size();
        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){
                if(list.get(i) > list.get(j)){
                    int temp1 = list.get(i);
                    int temp2 = list.get(j);
                    list.set(j, temp1);
                    list.set(i, temp2);
                }
            }
        }
        return list;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < n; i++){
            list.get(sc.nextInt());
        }
        ArrayList<Integer> ans = sortList(list);
        System.out.println(ans);
        sc.close();
    }
}

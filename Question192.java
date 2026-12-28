// ArrayList Intersection

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class Question192 {

    public static ArrayList<Integer> intersection(ArrayList<Integer> list1, ArrayList<Integer> list2) {
        int n1 = list1.size();
        int n2 = list2.size();
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        LinkedHashSet<Integer> ans = new LinkedHashSet<>();
        for(int i = 0; i < n1; i++){
            set.add(list1.get(i));
        }
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = 0; i < n2; i++){
            if(set.contains(list2.get(i))){
                ans.add(list2.get(i));
            }
        }
        for(int x : ans){
            arr.add(x);
        }
        return arr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list1 = new ArrayList<>();
        for(int i = 0; i < n; i++){
            list1.get(sc.nextInt());
        }
        int m = sc.nextInt();
        ArrayList<Integer> list2 = new ArrayList<>();
        for(int i = 0; i < m; i++){
            list2.get(sc.nextInt());
        }
        ArrayList<Integer> ans = intersection(list1, list2);
        System.out.println(ans);
        sc.close();
    }
}

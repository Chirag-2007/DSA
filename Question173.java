// Find Second Largest Element in ArrayList

import java.util.ArrayList;
import java.util.Scanner;

public class Question173 {

    public static int secondLargest(ArrayList<Integer> list) {
        int largest = Integer.MIN_VALUE;
        for(int i = 0; i < list.size(); i++){
            if(largest < list.get(i)){
                largest = list.get(i);
            }
        }
        int secondLargest = Integer.MIN_VALUE;
        for(int j = 0; j < list.size(); j++){
            if(secondLargest < list.get(j) && list.get(j) < largest){
                secondLargest = list.get(j);
            }
        }
        if(secondLargest == Integer.MIN_VALUE) return -1;
        return secondLargest;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < n; i++){
            list.add(sc.nextInt());
        }
        int ans = secondLargest(list);
        System.out.println(ans);
        sc.close();
    }
}

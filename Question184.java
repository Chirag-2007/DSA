// Pair with the given sum

import java.util.HashMap;
import java.util.Scanner;

public class Question184 {

    public static boolean pairSum(int arr[], int n, int k){
      HashMap<Integer, Integer> map = new HashMap<>();
      for(int i = 0; i < n; i++){
          if(map.containsKey(k - arr[i])){
              return true;
          }
          map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
      }
      return false;
  }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        boolean ans = pairSum(arr, n, k);
        System.out.println(ans);
        sc.close();
    }
}

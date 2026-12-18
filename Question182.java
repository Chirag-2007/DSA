// Kth distinct element

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Question182 {

    public static int kthDistinctElement(int arr[], int N, int K){
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < N; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        for(int i = 0; i < N; i++){
            if(map.containsKey(arr[i]) && map.get(arr[i]) == 1){
                list.add(arr[i]);
                map.remove(arr[i]);
            }
        }
        if(list.size() < K) return 0;
        return list.get(K - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for(int i = 0; i < N; i++){
            arr[i] = sc.nextInt();
        }
        int K = sc.nextInt();
        int ans = kthDistinctElement(arr, N, K);
        System.out.println(ans);
        sc.close();
    }
}

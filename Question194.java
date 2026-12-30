// Maximum Frequency in a sequence

import java.util.HashMap;
import java.util.Scanner;

public class Question194 {

    public static int maxFrequency(int A[], int n){
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxFreq = 0;
        int elm = 0;
        for(int i = 0; i < n; i++){
            map.put(A[i], map.getOrDefault(A[i], 0) + 1);
        }
        for(int i = 0; i < n; i++){
            if(map.containsKey(A[i])){
                if(maxFreq < map.get(A[i])){
                    maxFreq = map.get(A[i]);
                    elm = A[i];
                }
                else if(map.get(A[i]) == maxFreq && A[i] < elm){
                    elm = A[i];
                }
                map.remove(A[i]);
            }
        }
        return elm;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] A = new int[n];
        for(int i = 0; i < n; i++){
            A[i] = sc.nextInt();
        }
        int ans = maxFrequency(A, n);
        System.out.println(ans);
        sc.close();
    }
}

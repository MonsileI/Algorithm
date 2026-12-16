package 전체문제2026.December.Fifteenth;

import java.util.*;
import java.io.*;
public class BJ_32867_피아노_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int[]arr = new int[N];
        st = new StringTokenizer(br.readLine()," ");
        for(int i=0;i<N;i++) arr[i] = Integer.parseInt(st.nextToken());
        int min = arr[0]; int max = arr[0];
        int answer = 0;
        for(int i=1;i<N;i++){
            min = Math.min(min,arr[i]);
            max = Math.max(max,arr[i]);
            if(K<=max-min) {
                answer++;
                min = arr[i]; max = arr[i];
            }
        }
        System.out.println(answer);
    }
}

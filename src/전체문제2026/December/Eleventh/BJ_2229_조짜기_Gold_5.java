package 전체문제2026.December.Eleventh;

import java.util.*;
import java.io.*;
public class BJ_2229_조짜기_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[]arr = new int[N+1];
        int[]dp = new int[N+1];
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        for(int i=1;i<=N;i++) arr[i] = Integer.parseInt(st.nextToken());
        for(int i=1;i<=N;i++){
            int min = arr[i];
            int max = arr[i];
            for(int j=i;j<=N;j++){
                min = Math.min(min,arr[j]);
                max = Math.max(max,arr[j]);
                dp[j] = Math.max(dp[j],dp[i-1]+(max-min));
            }
        }
        System.out.println(dp[N]);
    }
}

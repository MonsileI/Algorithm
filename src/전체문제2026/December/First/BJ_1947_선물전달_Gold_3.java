package 전체문제2026.December.First;

import java.util.*;
import java.io.*;
public class BJ_1947_선물전달_Gold_3 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int MOD = 1000000000;
        int[]dp = new int[N+1];
        dp[1] = 0;
        if(N==1) {
            System.out.println(0);
            return;
        }
        dp[2] = 1;
        for(int i=3;i<=N;i++){
            dp[i] = (int)(((long)(i-1) * ((dp[i-1]+dp[i-2])%MOD))%MOD);
        }
        System.out.println(dp[N]);
    }
}

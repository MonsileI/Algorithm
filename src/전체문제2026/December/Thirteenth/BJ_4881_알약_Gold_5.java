package 전체문제2026.December.Thirteenth;

import java.util.*;
import java.io.*;
public class BJ_4881_알약_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int N = 30;
        long[]dp = new long[N+1];
        dp[0] = 1;
        for(int i=1;i<=N;i++){
            for(int j=0;j<i;j++){
                dp[i] += (dp[j] * dp[i-j-1]);
            }
        }
        while(true){
            N = Integer.parseInt(br.readLine());
            if(N==0) break;
            sb.append(dp[N]+"\n");
        }
        System.out.println(sb.toString());
    }
}

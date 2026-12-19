package 전체문제2026.December.Eighteenth;

import java.util.*;
import java.io.*;
public class BJ_17845_수강과목_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int M = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        int[][]dp = new int[N+1][M+1];
        int[]v = new int[N+1];
        int[]w = new int[N+1];
        for(int i=1;i<=N;i++){
            st= new StringTokenizer(br.readLine()," ");
            v[i] = Integer.parseInt(st.nextToken());
            w[i] = Integer.parseInt(st.nextToken());
        }
        for(int i=1;i<=N;i++){
            for(int j=0;j<=M;j++){
                dp[i][j] = dp[i-1][j];
                if(w[i]<=j){
                    dp[i][j] = Math.max(dp[i][j],dp[i-1][j-w[i]]+v[i]);
                }
            }
        }
        System.out.println(dp[N][M]);
    }
}

package 전체문제2026.December.Eigth;

import java.util.*;
import java.io.*;
public class BJ_13707_합분해2_Gold_4 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int[][]dp = new int[K+1][N+1];
        int MOD = 1000000000;
        Arrays.fill(dp[1],1);
        for(int i=2;i<=K;i++){
            dp[i][0] = 1;
            for(int j=1;j<=N;j++){
                dp[i][j] = ((dp[i-1][j]%MOD) + (dp[i][j-1]%MOD)) % MOD;
            }
        }
        System.out.println(dp[K][N]);
    }
}

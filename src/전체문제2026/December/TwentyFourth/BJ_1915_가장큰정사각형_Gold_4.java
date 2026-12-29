package 전체문제2026.December.TwentyFourth;

import java.util.*;
import java.io.*;
public class BJ_1915_가장큰정사각형_Gold_4 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int[][]map = new int[N][M];
        for(int i=0;i<N;i++){
            String str = br.readLine();
            for(int j=0;j<M;j++){
                map[i][j] = str.charAt(j) - '0';
            }
        }
        int[][]dp = new int[N][M];
        int max = 0;
        for(int i=0;i<N;i++) {
            dp[i][0] = map[i][0];
            max = Math.max(max,dp[i][0]);
        }
        for(int j=0;j<M;j++) {
            dp[0][j] = map[0][j];
            max = Math.max(max,dp[0][j]);
        }

        for(int i=1;i<N;i++){
            for(int j=1;j<M;j++){
                if(map[i][j]==1) {
                    dp[i][j] = Math.min(dp[i - 1][j - 1], Math.min(dp[i][j - 1], dp[i - 1][j])) + 1;
                }
                max = Math.max(max,dp[i][j]);
            }
        }
        System.out.println(max * max);

    }
}

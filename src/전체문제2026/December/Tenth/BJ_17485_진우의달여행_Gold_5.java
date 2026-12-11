package 전체문제2026.December.Tenth;

import java.util.*;
import java.io.*;
public class BJ_17485_진우의달여행_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int[][]map = new int[N][M+2];
        int[][][]dp = new int[N][M+2][3];
        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine()," ");
            for(int j=1;j<=M;j++){
                map[i][j] = Integer.parseInt(st.nextToken());
                Arrays.fill(dp[i][j],987654321);
            }
            map[i][0] = map[i][M+1] = 987654321;
        }
        for(int j=1;j<=M;j++) {
            for(int d=0;d<3;d++) {
                dp[0][j][d] = map[0][j];
            }
        }
        for(int i=0;i<N;i++){
            for(int d=0;d<3;d++){
                dp[i][0][d] = dp[i][M+1][d] = 987654321;
            }
        }
        for(int i=1;i<N;i++){
            for(int j=1;j<=M;j++){
                dp[i][j][0] = Math.min(dp[i-1][j-1][2],dp[i-1][j][1]) + map[i][j];
                dp[i][j][1] = Math.min(dp[i-1][j-1][2],dp[i-1][j+1][0]) + map[i][j];
                dp[i][j][2] = Math.min(dp[i-1][j+1][0],dp[i-1][j][1]) + map[i][j];
            }
        }
        int answer = 987654321;

        for(int j=1;j<=M;j++){
            for(int d=0;d<3;d++){
                answer = Math.min(answer,dp[N-1][j][d]);
            }
        }
        System.out.println(answer);

    }
}
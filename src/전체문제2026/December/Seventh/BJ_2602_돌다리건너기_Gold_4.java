package 전체문제2026.December.Seventh;

import java.util.*;
import java.io.*;

public class BJ_2602_돌다리건너기_Gold_4 {

    static char[] Alpha;
    static char[] Angel;
    static char[] Devil;

    static int N;
    static int adLen;
    static int answer;

    static int[][][] dp;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        Alpha = br.readLine().toCharArray();
        Angel = br.readLine().toCharArray();
        Devil = br.readLine().toCharArray();

        N = Alpha.length;
        adLen = Angel.length;

        dp = new int[2][N][adLen];

        for (int i = 0; i < adLen; i++) {
            if (Angel[i] == Alpha[0]) {
                dp[0][0][i] = 1;
            }

            if (Devil[i] == Alpha[0]) {
                dp[1][0][i] = 1;
            }
        }

        for (int k = 1; k < N; k++) {
            for (int i = 0; i < adLen; i++) {

                if (Angel[i] == Alpha[k]) {
                    for (int j = 0; j < i; j++) {
                        dp[0][k][i] += dp[1][k - 1][j];
                    }
                }

                if (Devil[i] == Alpha[k]) {
                    for (int j = 0; j < i; j++) {
                        dp[1][k][i] += dp[0][k - 1][j];
                    }
                }
            }
        }

        for (int i = 0; i < adLen; i++) {
            answer += dp[0][N - 1][i];
            answer += dp[1][N - 1][i];
        }

        System.out.println(answer);
    }
}

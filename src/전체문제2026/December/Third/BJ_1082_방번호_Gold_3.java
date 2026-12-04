package 전체문제2026.December.Third;

import java.util.*;
import java.io.*;
import java.math.BigInteger;

public class BJ_1082_방번호_Gold_3 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        int[] price = new int[N];
        for (int i = 0; i < N; i++) {
            price[i] = Integer.parseInt(st.nextToken());
        }

        int M = Integer.parseInt(br.readLine());

        BigInteger[][] dp = new BigInteger[N + 1][M + 1];

        for (int i = 0; i <= N; i++) {
            Arrays.fill(dp[i], BigInteger.ZERO);
        }

        for (int i = N - 1; 0 < i; i--) {
            int p = price[i];

            for (int j = 0; j <= M; j++) {
                dp[i][j] = dp[i + 1][j];

                if (p <= j) {
                    BigInteger candidate = dp[i][j - p]
                            .multiply(BigInteger.TEN)
                            .add(BigInteger.valueOf(i));

                    dp[i][j] = dp[i][j].max(candidate);
                }
            }
        }

        int zeroPrice = price[0];

        for (int j = 0; j <= M; j++) {
            dp[0][j] = dp[1][j];

            if (zeroPrice <= j) {
                BigInteger candidate = dp[0][j - zeroPrice]
                        .multiply(BigInteger.TEN);

                dp[0][j] = dp[0][j].max(candidate);
            }
        }

        BigInteger answer = dp[0][M];

        System.out.println(answer);
    }
}
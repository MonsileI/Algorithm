
package 전체문제2026.December.Fourteenth;

import java.util.*;
import java.io.*;

public class BJ_1430_공격_Gold_4 {
    static int X;
    static int Y;
    static int[][] top;
    static int N;
    static int R;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        N = Integer.parseInt(st.nextToken());
        R = Integer.parseInt(st.nextToken()); // 사정거리
        int D = Integer.parseInt(st.nextToken()); // 초기 에너지
        X = Integer.parseInt(st.nextToken());
        Y = Integer.parseInt(st.nextToken());

        top = new int[N + 1][2];

        for (int i = 1; i <= N; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            top[i][0] = Integer.parseInt(st.nextToken());
            top[i][1] = Integer.parseInt(st.nextToken());
        }

        top[0][0] = X;
        top[0][1] = Y;

        double answer = 0;
        int[][] pw = new int[N + 1][N + 1];
        int INF = 987654321;

        for (int i = 0; i <= N; i++) {
            Arrays.fill(pw[i], INF);
        }

        // 포탑 간 연결 관계 및 적과의 공격 가능 여부
        for (int i = 0; i <= N; i++) {
            for (int j = 0; j <= N; j++) {
                if (i == j) {
                    pw[i][j] = 0;
                    continue;
                }

                int dx = top[i][0] - top[j][0];
                int dy = top[i][1] - top[j][1];

                if (dx * dx + dy * dy <= R * R) {
                    pw[i][j] = 1;
                }
            }
        }

        // 플로이드-워셜
        // 0번 노드는 적이므로 경유 노드에서 제외
        for (int l = 1; l <= N; l++) {
            for (int i = 0; i <= N; i++) {
                for (int j = 0; j <= N; j++) {
                    pw[i][j] = Math.min(pw[i][j], pw[i][l] + pw[l][j]);
                }
            }
        }

        // 최단 거리별 에너지 계산
        double[] value = new double[N + 1];
        value[1] = D;

        for (int i = 2; i <= N; i++) {
            value[i] = value[i - 1] / 2;
        }

        for (int i = 1; i <= N; i++) {
            if (pw[i][0] == INF) continue;
            answer += value[pw[i][0]];
        }

        System.out.printf("%.2f%n", answer);
    }
}

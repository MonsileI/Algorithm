package 전체문제2026.December.Twentyfifth;

import java.util.*;
import java.io.*;

public class BJ_9328_열쇠_Gold_1 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();
        int[][] move = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
        int TC = Integer.parseInt(br.readLine());
        while (0 < TC) {
            st = new StringTokenizer(br.readLine(), " ");
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            char[][] map = new char[N + 2][M + 2];
            Queue<int[]> q = new ArrayDeque<>();
            int[][] visited = new int[N + 2][M + 2];
            for (int i = 0; i <= N + 1; i++) {
                map[i][0] = map[i][M + 1] = '.';
            }
            for (int j = 0; j <= M + 1; j++) {
                map[0][j] = map[N + 1][j] = '.';
            }
            for (int i = 0; i <= N + 1; i++) Arrays.fill(visited[i], -1);
            for (int i = 1; i <= N; i++) {
                String str = br.readLine();
                for (int j = 1; j <= M; j++) {
                    map[i][j] = str.charAt(j - 1);
                }
            }
            String str = br.readLine();
            int b = 0;
            if (!str.equals("0")) {
                for (int i = 0; i < str.length(); i++) {
                    b = b | 1 << (str.charAt(i) - 'a');
                }
            }
            q.offer(new int[]{0, 0, b});
            visited[0][0] = b;
            int answer = 0;
            while (!q.isEmpty()) {
                int[] c = q.poll();
                int i = c[0];
                int j = c[1];
                int bit = c[2] | b; // 1. 다른 경로에서 주운 열쇠(b)도 함께 반영!
                for (int d = 0; d < 4; d++) {
                    int ni = i + move[d][0];
                    int nj = j + move[d][1];
                    if (ni < 0 || nj < 0 || N + 1 < ni || M + 1 < nj) continue;
                    char ch = map[ni][nj];
                    if (ch == '*') continue; // 벽
                    if ('A' <= ch && ch <= 'Z') { // 열쇠 없음
                        if ((bit & 1 << (ch - 'A')) == 0) continue;
                    }
                    int tmpBit = bit;
                    if ('a' <= ch && ch <= 'z') {
                        tmpBit = tmpBit | 1 << (ch - 'a');
                        b |= tmpBit; // 2. 공용 열쇠 주머니 b에도 업데이트!
                        map[ni][nj] = '.'; // 주운 열쇠 맵에서 제거
                    }
                    if (ch == '$') {
                        map[ni][nj] = '.'; // 3. i, j가 아니라 ni, nj의 문서를 지움!
                        answer++;
                    }
                    if (visited[ni][nj] != -1 && (visited[ni][nj] & tmpBit) == tmpBit) continue;
                    visited[ni][nj] = tmpBit;
                    q.offer(new int[]{ni, nj, tmpBit});
                }
            }
            sb.append(answer + "\n");
            TC--;
        }
        System.out.println(sb.toString());
    }
}

package 전체문제2026.November.Twenteenth;

import java.util.*;
import java.io.*;
public class BJ_1041_주사위_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long N = Long.parseLong(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        long[] dice = new long[6];
        long totalSum = 0;
        long min1 = Long.MAX_VALUE;
        for (int i = 0; i < 6; i++) {
            dice[i] = Long.parseLong(st.nextToken());
            totalSum += dice[i];
            min1 = Math.min(min1, dice[i]);
        }

        if (N == 1) {
            long maxFace = 0;
            for (int i = 0; i < 6; i++) maxFace = Math.max(maxFace, dice[i]);
            System.out.println(totalSum - maxFace);
            return;
        }
        /*
        1. N - 2 x 4 * (N-1) -> 한면만 보이는 애들(최솟값)
        2. (N-1) * 4 -> 각각 모서리 (두 면) (최솟값, 두번째 값)
        3. 4 -> 위에 모서리(최소, 두번째, 세번째)
        4. N - 2 * 4 -> 맨 위에 가운데(최솟값, 두번째 값)
        5. (N-2)^2 -> 맨 위에 중간(최솟값)
        */
        // 마주보는 쌍: (0,5), (1,4), (2,3)
        long p0 = Math.min(dice[0], dice[5]);
        long p1 = Math.min(dice[1], dice[4]);
        long p2 = Math.min(dice[2], dice[3]);

        long[] pairs = {p0, p1, p2};
        Arrays.sort(pairs);

        long min2 = pairs[0] + pairs[1];
        long min3 = pairs[0] + pairs[1] + pairs[2];

        long count3 = 4L;
        long count2 = 8L * N - 12L;
        long count1 = 5L * (N - 2L) * (N - 2L) + 4L * (N - 2L);

        long answer = count3 * min3 + count2 * min2 + count1 * min1;
        System.out.println(answer);
    }
}

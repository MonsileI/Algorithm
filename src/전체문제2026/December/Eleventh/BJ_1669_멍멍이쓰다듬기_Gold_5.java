package 전체문제2026.December.Eleventh;

import java.util.*;
import java.io.*;

public class BJ_1669_멍멍이쓰다듬기_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        long F = Long.parseLong(st.nextToken());
        long S = Long.parseLong(st.nextToken());
        long Range = S - F;

        if (Range <= 2) {
            System.out.println(Range);
            return;
        }

        long start = 2; // 2일차 최대치
        long end = 4;   // 3일차 최대치 (3 ~ 4)
        long plus = 2;
        int day = 3;
        boolean flag = false;

        while (true) {
            if (start < Range && Range <= end) break;
            start = end;
            end += plus;
            if (!flag) plus++;
            flag = !flag;
            day++;
        }
        System.out.println(day);
    }
}
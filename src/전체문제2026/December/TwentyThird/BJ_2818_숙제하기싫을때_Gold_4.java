package 전체문제2026.December.TwentyThird;

import java.util.*;
import java.io.*;
public class BJ_2818_숙제하기싫을때_Gold_4 {
        static void rollRight(int[] dice) {
            int tmp = dice[6];
            dice[6] = dice[1];
            dice[1] = dice[5];
            dice[5] = dice[3];
            dice[3] = tmp;
        }

        static void rollLeft(int[] dice) {
            int tmp = dice[1];
            dice[1] = dice[6];
            dice[6] = dice[3];
            dice[3] = dice[5];
            dice[5] = tmp;
        }

        static void rollDown(int[] dice) {
            int tmp = dice[4];
            dice[4] = dice[3];
            dice[3] = dice[2];
            dice[2] = dice[1];
            dice[1] = tmp;
        }

        static long getRowSum(int[] dice, int C, boolean right) {

            // 4번 반복되는 윗면 숫자의 합
            int[] temp = dice.clone();
            long cycleSum = 0;

            for (int i = 0; i < 4; i++) {
                cycleSum += temp[1];

                if (right) rollRight(temp);
                else rollLeft(temp);
            }

            long sum = (C / 4) * cycleSum;

            // 나머지 칸 계산
            temp = dice.clone();

            for (int i = 0; i < C % 4; i++) {
                sum += temp[1];

                if (right) rollRight(temp);
                else rollLeft(temp);
            }

            return sum;
        }

        public static void main(String[] args) throws Exception {

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(System.in)
            );

            StringTokenizer st = new StringTokenizer(br.readLine());

            int R = Integer.parseInt(st.nextToken());
            int C = Integer.parseInt(st.nextToken());

            int[] dice = {0, 1, 2, 6, 5, 4, 3};

            long answer = 0;

            boolean right = true;

            for (int i = 0; i < R; i++) {

                answer += getRowSum(dice, C, right);

                // 실제 주사위는 C-1번 이동해야 하므로
                // 4번의 반복 주기를 제외한 만큼만 이동
                int move = (C - 1) % 4;

                for (int j = 0; j < move; j++) {
                    if (right) rollRight(dice);
                    else rollLeft(dice);
                }

                // 다음 행으로 이동
                if (i < R - 1) {
                    rollDown(dice);
                }

                right = !right;
            }

            System.out.println(answer);
        }
    }
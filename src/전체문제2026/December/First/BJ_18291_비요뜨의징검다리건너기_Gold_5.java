package 전체문제2026.December.First;

import java.util.*;
import java.io.*;
public class BJ_18291_비요뜨의징검다리건너기_Gold_5 {
    static long MOD = 1000000007;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb= new StringBuilder();
        int TC = Integer.parseInt(br.readLine());
        while(0<TC){
            int N = Integer.parseInt(br.readLine());
            sb.append(pow(2, N - 2)).append("\n");
            TC--;
        }
        System.out.println(sb.toString());
    }

    static long pow(long a, long b) {
        long result = 1;

        while (b > 0) {
            if (b % 2 == 1) {
                result = (result * a) % MOD;
            }

            a = (a * a) % MOD;
            b /= 2;
        }

        return result;
    }
}

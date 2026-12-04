package 전체문제2026.December.Third;

import java.util.*;
import java.io.*;
public class BJ_2502_떡먹는호랑이_Silver_1 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int D = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int[][]dp = new int[D+1][2];
        dp[1][0] = 1;
        dp[2][1] = 1;
        dp[3][0] = dp[3][1] = 1;
        for(int i=4;i<=D;i++){
            dp[i][0] = dp[i-1][1];
            dp[i][1] = dp[i-1][0] + dp[i-1][1];
        }
        int x = dp[D][0];
        int y = dp[D][1];
        K -= (x+y);
        int xNum = 1;
        int yNum = 1;
        while(0<K){
            if(K%y==0){
                yNum += K/y;
                break;
            }
            xNum++;
            K -= x;
        }
        System.out.println(xNum+"\n"+yNum);
    }
}

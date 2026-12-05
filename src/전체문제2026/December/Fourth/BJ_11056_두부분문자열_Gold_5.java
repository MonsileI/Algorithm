package 전체문제2026.December.Fourth;

import java.util.*;
import java.io.*;
public class BJ_11056_두부분문자열_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char[]a = br.readLine().toCharArray();
        char[]b = br.readLine().toCharArray();
        int aLen = a.length;
        int bLen = b.length;
        int[][]dp = new int[aLen+1][bLen+1];
        
        for(int i=1;i<=aLen;i++){
            char ch = a[i-1];
            for(int j=1;j<=bLen;j++){
                if(ch==b[j-1]){
                    dp[i][j] = dp[i-1][j-1] + 1;
                }else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        System.out.println(aLen+bLen-dp[aLen][bLen]);
    }
}

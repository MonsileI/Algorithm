package 전체문제2026.December.Ninteenth;

import java.util.*;
import java.io.*;
public class BJ_9252_LCS2_Gold_3 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb=  new StringBuilder();
        String a = br.readLine();
        String b = br.readLine();
        int aLen = a.length();
        int bLen = b.length();
        int[][]dp = new int[aLen+1][bLen+1];
        for(int i=1;i<=aLen;i++){
            char aCh = a.charAt(i-1);
            for(int j=1;j<=bLen;j++){
                char bCh = b.charAt(j-1);
                if(aCh==bCh){
                    dp[i][j] = dp[i-1][j-1] +1;
                }else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        int i = a.length();
        int j = b.length();
        while(true){
            if(dp[i][j]==0) break;
            if(dp[i][j]==dp[i-1][j]) i--;
            else if(dp[i][j]==dp[i][j-1]) j--;
            else if(dp[i][j]==dp[i-1][j-1]+1){
                sb.append(a.charAt(i-1));
                i--;j--;
            }
        }
        System.out.println(dp[aLen][bLen]);
        System.out.println(sb.reverse().toString());
    }
}

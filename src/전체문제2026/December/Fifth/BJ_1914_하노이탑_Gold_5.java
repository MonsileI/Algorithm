package 전체문제2026.December.Fifth;

import java.math.BigInteger;
import java.util.*;
import java.io.*;
public class BJ_1914_하노이탑_Gold_5 {
    static int N;
    static StringBuilder sb;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        sb = new StringBuilder();
        if(N<=20) dfs(1,3,2,0);
        BigInteger[]dp = new BigInteger[N+1];
        dp[1] = BigInteger.ONE;
        BigInteger plus = BigInteger.TWO;
        for(int i=2;i<=N;i++) {
            dp[i] = dp[i-1].add(plus);
            plus = plus.multiply(BigInteger.valueOf(2));
        }
        System.out.println(dp[N]);
        System.out.println(sb.toString());
    }
    static void dfs(int from,int to,int mid,int depth){
        if(depth==N) return;

        dfs(from,mid,to,depth+1);
        sb.append(from+" "+to+"\n");
        dfs(mid,to,from,depth+1);
    }
}

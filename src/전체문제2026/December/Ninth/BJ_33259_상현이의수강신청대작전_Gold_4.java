package 전체문제2026.December.Ninth;

import java.util.*;
import java.io.*;
public class BJ_33259_상현이의수강신청대작전_Gold_4 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int[]w = new int[N+1];
        int[]v = new int[N+1];
        int[][]dp = new int[N+1][M+1];
        for(int i=1;i<=N;i++){
            st = new StringTokenizer(br.readLine()," ");
            v[i] = Integer.parseInt(st.nextToken());
            w[i] = Integer.parseInt(st.nextToken());
        }
        for(int i=1;i<=N;i++){
            for(int j=0;j<=M;j++){
                dp[i][j] = dp[i-1][j];
                if(w[i]<=j){
                    dp[i][j] = Math.max(dp[i][j],dp[i-1][j-w[i]]+v[i]);
                }
            }
        }
        int weight = M;
        int idx = N;
        Stack<Integer> stack = new Stack<>();
        while(0<idx && 0<weight){
            if(dp[idx][weight]!=dp[idx-1][weight]){
                weight -= w[idx];
                stack.add(idx);
            }
            idx--;
        }
        if(stack.isEmpty()) {
            System.out.println(-1);
            return;
        }
        StringBuilder sb= new StringBuilder();
        sb.append(stack.size()).append("\n");
        while(!stack.isEmpty()) sb.append(stack.pop()).append(" ");
        System.out.println(sb.toString());
    }
}

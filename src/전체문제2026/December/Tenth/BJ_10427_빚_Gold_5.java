package 전체문제2026.December.Tenth;

import java.util.*;
import java.io.*;
public class BJ_10427_빚_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();
        int TC = Integer.parseInt(br.readLine());
        while(0<TC){
            st= new StringTokenizer(br.readLine()," ");
            int N = Integer.parseInt(st.nextToken());
            long[]sum = new long[N+1];
            long[]arr = new long[N+1];
            for(int i=1;i<=N;i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(arr);
            for(int i=1;i<=N;i++) sum[i] = sum[i-1] + arr[i];
            long answer = 0;
            for(int cnt=2;cnt<=N;cnt++){
                long min = Long.MAX_VALUE;
                for(int i=cnt;i<=N;i++){
                    min = Math.min(min,((arr[i] * cnt) - (sum[i] - sum[i-cnt])));
                }
                answer += min;
            }
            sb.append(answer).append("\n");
            TC--;
        }
        System.out.println(sb.toString());
    }
}

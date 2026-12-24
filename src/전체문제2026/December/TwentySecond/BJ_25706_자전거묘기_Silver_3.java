package 전체문제2026.December.TwentySecond;

import java.util.*;
import java.io.*;
public class BJ_25706_자전거묘기_Silver_3 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int[]arr = new int[N];
        int[]sumArr = new int[N];
        for(int i=0;i<N;i++) arr[i] = Integer.parseInt(st.nextToken());
        sumArr[N-1] = 1;
        for(int i=N-2;-1<i;i--){
            if(arr[i]==0) {
                sumArr[i] = sumArr[i+1] + 1;
                continue;
            }
            int range = i + arr[i] + 1;
            if(N-1<range) sumArr[i] = 1;
            else{
                sumArr[i] = sumArr[range] + 1;
            }
        }
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<N;i++) sb.append(sumArr[i]+" ");
        System.out.println(sb.toString());
    }
}

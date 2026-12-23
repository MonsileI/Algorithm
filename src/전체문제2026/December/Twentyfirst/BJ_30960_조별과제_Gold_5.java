package 전체문제2026.December.Twentyfirst;

import java.util.*;
import java.io.*;
public class BJ_30960_조별과제_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int[]arr = new int[N];
        for(int i=0;i<N;i++) arr[i] = Integer.parseInt(st.nextToken());
        Arrays.sort(arr);
        long[]leftSum = new long[N];
        long[]rightSum = new long[N];
        boolean flag = true;
        for(int i=1;i<N;i++){
            leftSum[i] += leftSum[i-1];
            if(flag) leftSum[i] += arr[i] - arr[i-1];
            flag = !flag;
        }
        flag = true;
        for(int i=N-2;-1<i;i--){
            rightSum[i] += rightSum[i+1];
            if(flag)rightSum[i] += arr[i+1] - arr[i];
            flag = !flag;
        }
        //세개짜리
        long answer = Long.MAX_VALUE;
        for(int i=2;i<N;i+=2){
            long diff = arr[i] - arr[i-2];
            //왼쪽 플러스
            if(2<i) diff += leftSum[i-2];
            if(i<N-2) diff += rightSum[i];
            answer = Math.min(answer,diff);
        }
        System.out.println(answer);

    }
}

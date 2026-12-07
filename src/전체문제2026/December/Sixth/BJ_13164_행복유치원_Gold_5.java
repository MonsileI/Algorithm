package 전체문제2026.December.Sixth;


import java.util.*;
import java.io.*;
public class BJ_13164_행복유치원_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int[]arr = new int[N];
        int[]diff = new int[N-1];
        st =new StringTokenizer(br.readLine()," ");
        for(int i=0;i<N;i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            if(i!=0) diff[i-1] = arr[i] - arr[i-1];
        }
        Arrays.sort(diff);
        int answer = 0;
        for(int i=0;i<N-K;i++) answer += diff[i];
        System.out.println(answer);

    }
}
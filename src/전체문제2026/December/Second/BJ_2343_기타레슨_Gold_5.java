package 전체문제2026.December.Second;

import java.util.*;
import java.io.*;
public class BJ_2343_기타레슨_Gold_5 {
    static int N;
    static int []arr;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        long L = 0; long R = 0;
        arr = new int[N];
        st = new StringTokenizer(br.readLine()," ");
        for(int i=0;i<N;i++){
            arr[i] = Integer.parseInt(st.nextToken());
            L = Math.max(L,arr[i]);
            R += arr[i];
        }
        while(L<R){
            long mid = (L+R)/2;
            if(calc(mid) <= M) R = mid;
            else L = mid+1;
        }
        System.out.println(L);
    }
    static int calc(long mid){
        int range = arr[0];
        int cnt = 1;
        for(int i=1;i<N;i++){
            if(mid<range+arr[i]){
                cnt++;
                range = arr[i];
            }else{
                range += arr[i];
            }
        }
        return cnt;
    }
}

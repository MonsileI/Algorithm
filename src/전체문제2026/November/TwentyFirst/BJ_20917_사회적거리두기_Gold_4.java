package 전체문제2026.November.TwentyFirst;

import java.util.*;
import java.io.*;
public class BJ_20917_사회적거리두기_Gold_4 {
    static int N;
    static int [] arr;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb= new StringBuilder();
        int TC = Integer.parseInt(br.readLine());
        while(0<TC){
            st=  new StringTokenizer(br.readLine()," ");
            N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            arr= new int[N];
            st =new StringTokenizer(br.readLine()," ");
            for(int i=0;i<N;i++) arr[i] = Integer.parseInt(st.nextToken());
            Arrays.sort(arr);
            int L =0; int R = arr[N-1];
            while(L<R){
                int mid = (L+R)/2;
                if(calc(mid)<M) R = mid;
                else L = mid+1;
            }
            sb.append(L+"\n");
            TC--;
        }
        System.out.println(sb.toString());
    }
    static int calc(int mid){
        int before = arr[0];
        int cnt = 1;
        for(int i=1;i<N;i++){
            if(mid < arr[i] - before){
                before = arr[i];
                cnt++;
            }
        }
        return cnt;
    }
}

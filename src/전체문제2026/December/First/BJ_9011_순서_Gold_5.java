package 전체문제2026.December.First;

import java.util.*;
import java.io.*;
public class BJ_9011_순서_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();
        int TC = Integer.parseInt(br.readLine());
        while(0<TC){
            int N = Integer.parseInt(br.readLine());
            int[]arr = new int[N];
            st= new StringTokenizer(br.readLine()," ");
            for(int i=0;i<N;i++)arr[i] = Integer.parseInt(st.nextToken());
            int[]answer=  new int[N];
            boolean flag = false;
            for(int i=N;0<i;i--){
                int cnt = 0;
                flag = false;
                for(int j=N-1;-1<j;j--){
                    if(i<answer[j]) {
                        cnt++;
                        continue;
                    }
                    int diff = arr[j] - cnt + (N-j);
                    if(diff==i){
                        answer[j] = i;
                        flag = true;
                        break;
                    }
                }
                if(!flag){
                    break;
                }
            }
            if(!flag) sb.append("IMPOSSIBLE");
            else{
                for(int i=0;i<N;i++){
                    sb.append(answer[i]+" ");
                }
            }
            sb.append("\n");
            TC--;
        }
        System.out.println(sb.toString());
    }
}

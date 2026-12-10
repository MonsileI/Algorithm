package 전체문제2026.December.Ninth;

import java.util.*;
import java.io.*;
public class BJ_1544_사이클단어_Silver_4 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int answer = 0;
        boolean []visited=  new boolean[N];
        String[]arr = new String[N];
        for(int i=0;i<N;i++)arr[i] = br.readLine();
        for(int i=0;i<N;i++){
            if(visited[i]) continue;
            answer++;
            int len = arr[i].length();
            for(int j=i+1;j<N;j++){
                if(len!=arr[j].length()) continue;
                if(calc(arr[i],arr[j],len)){
                    visited[j] = true;
                }
            }
        }
        System.out.println(answer);
    }
    static boolean calc(String a,String b,int len){
        int bIdx = 0;
        boolean flag = false;
        while(bIdx<len){
            int idx = bIdx;
            for(int i=0;i<len;i++){
                if(a.charAt(i)!=b.charAt((idx)%len)) break;
                idx++;
                if(i==len-1){
                    flag = true;
                }
            }
            bIdx++;
        }
        return flag;
    }
}

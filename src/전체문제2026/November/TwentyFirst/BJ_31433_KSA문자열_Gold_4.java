package 전체문제2026.November.TwentyFirst;

import java.util.*;
import java.io.*;
public class BJ_31433_KSA문자열_Gold_4 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        int N = str.length();
        int answer = calc(str,0,N);
        answer = Math.min(answer,calc("K"+str,1,N));
        answer = Math.min(answer,calc("KS"+str,2,N));
        System.out.println(answer);
    }
    static int calc(String str,int cnt,int N){
        char[]KSA = {'K','S','A'};
        int idx = 0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==KSA[idx%3]) idx++;
            else cnt++;
        }
        return cnt + Math.abs(idx- N);
    }
}

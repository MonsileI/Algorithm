package 전체문제2026.November.TwentyFirst;

import java.util.*;
import java.io.*;
public class BJ_13414_오셀로재배치_Silver_4 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int TC = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        while(0<TC){
            int N = Integer.parseInt(br.readLine());
            char[]f = br.readLine().toCharArray();
            char[]s = br.readLine().toCharArray();
            int answer = 0;
            int wCnt = 0; int bCnt = 0;
            for(int i=0;i<N;i++){
                if(f[i]!=s[i]) {
                    if(f[i]=='W')wCnt++;
                    else bCnt++;
                    answer++;
                }
            }
            answer = Math.min(answer,Math.min(wCnt,bCnt) + Math.abs(wCnt-bCnt));
            sb.append(answer+"\n");
            TC--;
        }
        System.out.println(sb.toString());
    }
}

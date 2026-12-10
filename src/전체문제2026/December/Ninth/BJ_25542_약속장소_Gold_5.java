package 전체문제2026.December.Ninth;

import java.util.*;
import java.io.*;
public class BJ_25542_약속장소_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int N = Integer.parseInt(st.nextToken());
        int L = Integer.parseInt(st.nextToken());
        int[][]arr=  new int[N][L];
        String[]str = new String[N];
        char[]answer = new char[L];
        String alphabat = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        for(int i=0;i<N;i++) str[i] = br.readLine();
        for(int j=0;j<L;j++){
            int[]alpha = new int[26];
            for(int i=0;i<N;i++){
                alpha[str[i].charAt(j)-'A']++;
            }
            int max = 0;
            char al = '*';
            for(int i=0;i<26;i++){
                if(max<alpha[i]){
                    max = alpha[i];
                    al = alphabat.charAt(i);
                }
            }
            answer[j] = al;
            for(int i=0;i<N;i++){
                if(str[i].charAt(j)!=al) arr[i][j]++;
            }
        }
        for(int i=0;i<N;i++){
            int cnt = 0;
            for(int j=0;j<L;j++){
                if(arr[i][j]==1) cnt++;
                if(1<cnt){
                    arr[i][j] = 0;
                    cnt--;
                     for(int l=0;l<N;l++){
                         if(str[i].charAt(j)==str[l].charAt(j)){
                                arr[l][j] = 0;
                         }else{
                                arr[l][j] = 1;
                         }
                     }
                     answer[j] = str[i].charAt(j);
                }
            }
        }
        boolean flag = true;
        OuterLoop:
        for(int i=0;i<N;i++){
            int cnt = 0;
            for(int j=0;j<L;j++){
                if(arr[i][j]==1) cnt++;
                if(1<cnt){
                    flag = false;
                    break OuterLoop;
                }
            }
        }
        if(flag) {
            StringBuilder sb=  new StringBuilder();
            for(int i=0;i<L;i++) sb.append(answer[i]);
            System.out.println(sb.toString());
        }
        else System.out.println("CALL FRIEND");
    }
}

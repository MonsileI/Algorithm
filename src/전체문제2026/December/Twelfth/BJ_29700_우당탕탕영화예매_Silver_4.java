package 전체문제2026.December.Twelfth;

import java.util.*;
import java.io.*;
public class BJ_29700_우당탕탕영화예매_Silver_4 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        int answer = 0;
        for(int i=0;i<N;i++){
            String str = br.readLine();
            int cnt  = 0;
            for(int j=0;j<M;j++){
                if(str.charAt(j)=='0'){
                    cnt++;
                }
                else{
                    if(C<=cnt){
                        answer += (cnt-C)+1;
                    }
                    cnt = 0;
                }
            }
            if(C<=cnt){
                answer += (cnt-C)+1;
            }
        }
        System.out.println(answer);
    }
}

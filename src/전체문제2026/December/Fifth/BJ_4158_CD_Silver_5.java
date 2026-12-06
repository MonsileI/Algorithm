package 전체문제2026.December.Fifth;

import java.util.*;
import java.io.*;
public class BJ_4158_CD_Silver_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st= null;
        StringBuilder sb=  new StringBuilder();
        while(true){
            st = new StringTokenizer(br.readLine()," ");
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            if(N==0 && M==0) break;
            Set<Integer> set=  new HashSet<>();
            int answer=0;
            for(int i=0;i<N;i++) set.add(Integer.parseInt(br.readLine()));
            for(int i=0;i<M;i++){
                int num = Integer.parseInt(br.readLine());
                if(set.contains(num)) answer++;
            }
            sb.append(answer+"\n");
        }
        System.out.println(sb.toString());

    }
}

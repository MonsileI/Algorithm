package 전체문제2026.December.First;

import java.util.*;
import java.io.*;
public class BJ_16139_인간_컴퓨터상호작용_Silver_1 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb = new StringBuilder();
        char[]arr = br.readLine().toCharArray();
        int N = arr.length;
        int[][]alpha = new int[N][27];
        for(int i=0;i<N;i++){
            int idx = arr[i] -'a';
            idx++;
            alpha[i][idx]++;
            if(i==0) continue;
            for(int j=1;j<=26;j++){
                alpha[i][j] += alpha[i-1][j];
            }
        }
        int Q = Integer.parseInt(br.readLine());
        while(0<Q){
            st = new StringTokenizer(br.readLine()," ");
            char ch = st.nextToken().charAt(0);
            int idx = ch - 'a';
            idx++;
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            int start = 0;
            if(s!=0) start = alpha[s-1][idx];
            int end = alpha[e][idx];
            sb.append(end - start+"\n");
            Q--;
        }
        System.out.println(sb.toString());

    }
}

package 전체문제2026.December.TwentySecond;

import java.util.*;
import java.io.*;
public class BJ_34926_공룡게임_Silver_3 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        char[] arr = br.readLine().toCharArray();
        boolean[]check = new boolean[N];
        if(arr[0]=='_') check[0] = true;
        for(int i=1;i<N;i++){
            if(arr[i]=='#') continue;
            if(check[i-1]) check[i] = true;
            if(K<=i){
                if(check[i-K]) check[i] = true;
            }
        }
        System.out.println(check[N-1] ? "YES" : "NO");
    }
}

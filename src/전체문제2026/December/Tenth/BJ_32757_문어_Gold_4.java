package 전체문제2026.December.Tenth;

import java.util.*;
import java.io.*;
public class BJ_32757_문어_Gold_4 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        if(N<=K) System.out.println(0);
        else{
            if(N%2 == 0 || K%2==0 ) System.out.println(N);
            else System.out.println(N-1);

        }
    }
}

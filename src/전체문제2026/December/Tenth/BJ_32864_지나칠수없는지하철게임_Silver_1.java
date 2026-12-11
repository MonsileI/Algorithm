package 전체문제2026.December.Tenth;

import java.util.*;
import java.io.*;
public class BJ_32864_지나칠수없는지하철게임_Silver_1 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int[]arr = new int[N];
        for(int i=0;i<N;i++) arr[i] = Integer.parseInt(st.nextToken());
        int one = 0;
        for(int i=1;i<N;i++){
            if(arr[i]==0) break;
            one++;
        }
        if(one%2==1) System.out.println("alsdkffhgk");
        else System.out.println("mnx");
    }
}

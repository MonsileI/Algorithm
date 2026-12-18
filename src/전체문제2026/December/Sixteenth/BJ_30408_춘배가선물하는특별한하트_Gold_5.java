package 전체문제2026.December.Sixteenth;

import java.util.*;
import java.io.*;
public class BJ_30408_춘배가선물하는특별한하트_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        long num = Long.parseLong(st.nextToken());
        long goal = Long.parseLong(st.nextToken());
        boolean odd = false;
        while(true){
            if(num<=goal) break;
            if(num%2==1) {
                odd = true;
                num--;
            };
            num /= 2;
        }
        if(num==goal || (odd && num+1==goal)) System.out.println("YES");
        else System.out.println("NO");

    }
}

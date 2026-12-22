package 전체문제2026.December.Twelfth;

import java.util.*;
import java.io.*;
public class BJ_1459_걷기_Silver_3 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int X = Integer.parseInt(st.nextToken());
        int Y = Integer.parseInt(st.nextToken());
        int Straight = Integer.parseInt(st.nextToken());
        int Cross = Integer.parseInt(st.nextToken());
        long answer = (long)(X+Y) * Straight;
        int min = Math.min(X,Y);
        int max = Math.max(X,Y);
        long other = (long)min*Cross;
        other += (long)Math.min(Straight,Cross) * (max-min);
        if(Cross<Straight && (max-min)%2==1){
            other += (Straight-Cross);
        }
        answer = Math.min(answer,other);
        System.out.println(answer);
    }
}
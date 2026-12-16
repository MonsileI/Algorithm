package 전체문제2026.December.Fifteenth;

import java.util.*;
import java.io.*;
public class BJ_1756_피자굽기_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int D = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        if(D<M) {
            System.out.println(0);
            return;
        }
        st = new StringTokenizer(br.readLine()," ");
        int[]oven = new int[D];
        for(int i=0;i<D;i++) {
            oven[i] = Integer.parseInt(st.nextToken());
            if(0<i)oven[i] = Math.min(oven[i],oven[i-1]);
        }
        st = new StringTokenizer(br.readLine()," ");
        int endIdx = D - 1;
        for(int i=0;i<M;i++){
            int num = Integer.parseInt(st.nextToken());
            int L = 0;
            int R = endIdx;
            int result = -1;

            while(L<=R){
                int mid = (L+R)/2;
                if(num<=oven[mid]) {
                    result = mid;
                    L = mid + 1;
                }
                else R = mid-1;
            }
            if (result == -1) {
                System.out.println(0);
                return;
            }
            endIdx = result - 1;
        }
        System.out.println(endIdx + 2);
    }
}

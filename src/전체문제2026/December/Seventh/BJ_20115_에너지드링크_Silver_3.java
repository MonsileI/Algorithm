package 전체문제2026.December.Seventh;

import java.util.*;
import java.io.*;
public class BJ_20115_에너지드링크_Silver_3 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        double[]arr = new double[N];
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        for(int i=0;i<N;i++) arr[i] = Integer.parseInt(st.nextToken());
        Arrays.sort(arr);
        double answer = arr[N-1];
        for(int i=0;i<N-1;i++){
            answer += arr[i]/2;
        }
        System.out.println(answer);
    }
}

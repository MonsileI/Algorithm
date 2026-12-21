package 전체문제2026.December.Ninteenth;

import java.util.*;
import java.io.*;
public class BJ1992_쿼드트리_Silver_1 {
    static StringBuilder sb;
    static int[][]map;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        sb = new StringBuilder();
        int N = Integer.parseInt(br.readLine());
        map = new int[N][N];
        for(int i=0;i<N;i++){
            String str = br.readLine();
            for(int j=0;j<N;j++){
                map[i][j] = str.charAt(j) - '0';
            }
        }
        dfs(0,0,N);
        System.out.println(sb.toString());

    }
    static void dfs(int y,int x,int size){
        boolean flag = true;
        OuterLoop:
        for(int i=y;i<y+size;i++){
            for(int j=x;j<x+size;j++){
                if(map[y][x]!=map[i][j]){
                    flag= false;
                    break OuterLoop;
                }
            }
        }
        if(flag){
            sb.append(map[y][x]);
            return;
        }
        sb.append("(");
        dfs(y,x,size/2);
        dfs(y,x+size/2,size/2);
        dfs(y+size/2,x,size/2);
        dfs(y+size/2,x+size/2,size/2);
        sb.append(")");

    }
}

package 전체문제2026.November.TwentyFirst;

import java.util.*;
import java.io.*;
public class BJ_30702_국기색칠하기_Gold_5 {
    static int N,M;
    static int[][]move = {{-1,0},{0,1},{1,0},{0,-1}};
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        char[][]fMap = new char[N][M];
        char[][]sMap = new char[N][M];
        boolean[][]fVisited = new boolean[N][M];
        boolean[][]sVisited = new boolean[N][M];
        for(int i=0;i<N;i++) fMap[i] = br.readLine().toCharArray();
        for(int i=0;i<N;i++) sMap[i] = br.readLine().toCharArray();
        for(int i=0;i<N;i++){
            for(int j=0;j<M;j++){
                if(!fVisited[i][j]) {
                    bfs(i,j,fMap,fVisited,sMap[i][j]);
                }
            }
        }
        boolean flag = true;
        OuterLoop:
        for(int i=0;i<N;i++){
            for(int j=0;j<M;j++){
                if(fMap[i][j]!=sMap[i][j]){
                    flag = false;
                    break OuterLoop;
                }
            }
        }
        System.out.println(flag ? "YES" : "NO");
    }
    static void bfs(int y,int x,char[][]map,boolean[][]visited,char change){
        visited[y][x] = true;
        char shape = map[y][x];
        map[y][x] = change;
        Queue<int[]> q= new ArrayDeque<>();
        q.offer(new int[]{y,x});
        while(!q.isEmpty()){
            int[]c = q.poll();
            int i = c[0]; int j = c[1];
            for(int d=0;d<4;d++){
                int ni = i + move[d][0];
                int nj = j  +move[d][1];
                if(ni<0||nj<0||N-1<ni||M-1<nj) continue;
                if(visited[ni][nj]) continue;
                if(map[ni][nj]!=shape) continue;
                visited[ni][nj] = true;
                map[ni][nj] = change;
                q.offer(new int[]{ni,nj});
            }
        }

    }
}

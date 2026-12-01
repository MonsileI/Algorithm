package 전체문제2026.December.First;

import java.util.*;
import java.io.*;
public class BJ_10026_적록색약_Gold_5 {
    static int N;
    static char[][]map;
    static char[][]rgMap;
    static boolean[][]visited;
    static boolean[][]rgVisited;
    static int[][]move = {{-1,0},{0,1},{1,0},{0,-1}};
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        map = new char[N][N];
        rgMap = new char[N][N];
        visited = new boolean[N][N];
        rgVisited = new boolean[N][N];
        for(int i=0;i<N;i++){
            String str = br.readLine();
            for(int j=0;j<N;j++){
                map[i][j] = str.charAt(j);
                rgMap[i][j] = str.charAt(j);
                if(map[i][j]=='G') rgMap[i][j] = 'R';
            }
        }
        int cnt = 0;
        int rgCnt = 0;
        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                if(!visited[i][j]){
                    cnt++;
                    bfs(i,j,map,visited);
                }
                if(!rgVisited[i][j]){
                    rgCnt++;
                    bfs(i,j,rgMap,rgVisited);
                }
            }
        }
        System.out.println(cnt+" "+rgCnt);
    }
    static void bfs(int y,int x,char[][]map,boolean[][]visited){
        char shape = map[y][x];
        Queue<int[]> q= new ArrayDeque<>();
        q.offer(new int[]{y,x});
        while(!q.isEmpty()){
            int[]c = q.poll();
            int i = c[0]; int j = c[1];
            for(int d=0;d<4;d++){
                int ni = i + move[d][0];
                int nj = j + move[d][1];
                if(ni<0||nj<0||N-1<ni||N-1<nj) continue;
                if(visited[ni][nj]) continue;
                if(map[ni][nj]!=shape) continue;
                visited[ni][nj] = true;
                q.offer(new int[]{ni,nj});
            }
        }
    }
}

package 전체문제2026.November.Twenteenth;

import java.util.*;
import java.io.*;
public class BJ_14502_연구소_Gold_4 {
    static int N,M;
    static int[][]map;
    static Queue<int[]> virusQ;
    static List<int[]> zeroList;
    static int[][]move = {{-1,0},{0,1},{1,0},{0,-1}};
    static int answer;
    static int zeroSize;
    static boolean[][] virusVisited;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        map = new int[N][M];
        virusVisited = new boolean[N][M];
        virusQ = new ArrayDeque<>();
        zeroList = new ArrayList<>();
        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine()," ");
            for(int j=0;j<M;j++){
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j]==0) zeroList.add(new int[]{i,j});
                if(map[i][j]==2){
                    virusQ.offer(new int[]{i,j});
                    virusVisited[i][j] = true;
                }
            }
        }
        zeroSize = zeroList.size();
        comb(0,0);
        System.out.println(answer);
    }
    static void calc(){
        Queue<int[]> q = new ArrayDeque<>();
        for (int[] virus : virusQ) {
            q.offer(virus.clone());
        }
        boolean [][] visited= new boolean[N][M];
        for(int i=0;i<N;i++) {
            for(int j=0;j<M;j++){
                visited[i][j] = virusVisited[i][j];
            }
        }
        int cnt = zeroSize - 3; //3개 벽 세웠으니까 -3
        while(!q.isEmpty()){
            int[]c = q.poll();
            int i = c[0]; int j = c[1];
            for(int d=0;d<4;d++){
                int ni = i + move[d][0];
                int nj = j + move[d][1];
                if(ni<0||nj<0||N-1<ni||M-1<nj) continue;
                if(visited[ni][nj]) continue;
                visited[ni][nj] = true;
                if(map[ni][nj]==1) continue;
                if(map[ni][nj]==0) cnt--; //바이러스가 퍼졌으니 cnt--;
                q.offer(new int[]{ni,nj}); //바이러스를 만나거나 0이면 퍼뜨리기
            }
            if(cnt<=answer) return;
        }
        answer = Math.max(answer,cnt);
    }
    static void comb(int depth, int start){
        if(depth==3){
            calc();
            return;
        }
        for(int i=start;i<zeroSize;i++){
            map[zeroList.get(i)[0]][zeroList.get(i)[1]] = 1;
            comb(depth+1,i+1);
            map[zeroList.get(i)[0]][zeroList.get(i)[1]] = 0;
        }

    }
}

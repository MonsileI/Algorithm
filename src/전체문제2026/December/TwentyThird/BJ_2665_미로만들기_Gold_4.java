package 전체문제2026.December.TwentyThird;

import java.util.*;
import java.io.*;
public class BJ_2665_미로만들기_Gold_4 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[][]map = new int[N][N];
        int[][]move = {{-1,0},{0,1},{1,0},{0,-1}};
        boolean[][]visited = new boolean[N][N];
        int INF = 987654321;
        for(int i=0;i<N;i++){
            String str = br.readLine();
            for(int j=0;j<N;j++){
                map[i][j] = str.charAt(j) - '0';
            }
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((o1,o2) -> o1[2] - o2[2]);
        int start = map[0][0] == 0 ? 1 : 0;
        pq.offer(new int[]{0,0,start});
        visited[0][0] = true;
        int answer = INF;
        while(!pq.isEmpty()){
            int[]c = pq.poll();
            int i = c[0]; int j =c[1]; int cnt = c[2];
            if(i==N-1 && j==N-1){
                answer = cnt;
                break;
            }
            for(int d=0;d<4;d++){
                int ni = i + move[d][0];
                int nj = j + move[d][1];
                if(ni<0||nj<0||N-1<ni||N-1<nj) continue;
                if(visited[ni][nj]) continue;
                visited[ni][nj] = true;
                int tmp = cnt;
                if(map[ni][nj]==0) tmp++;

                pq.offer(new int[]{ni,nj,tmp});
            }
        }
        System.out.println(answer);
    }
}

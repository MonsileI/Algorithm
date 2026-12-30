package 전체문제2026.December.Twentyfifth;

import java.util.*;
import java.io.*;
public class BJ_1261_알고스팟_Gold_4 {
    static class Node implements Comparable<Node>{
        int i;int j;int cnt;

        public Node(int i, int j, int cnt) {
            this.i = i;
            this.j = j;
            this.cnt = cnt;
        }

        @Override
        public int compareTo(Node o) {
            return cnt - o.cnt;
        }
    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int[][]move = {{-1,0},{0,1},{1,0},{0,-1}};
        int M = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        int[][]map = new int[N][M];
        for(int i=0;i<N;i++){
            String str=  br.readLine();
            for(int j=0;j<M;j++){
                map[i][j] = str.charAt(j) - '0';
            }
        }
        PriorityQueue<Node> pq = new PriorityQueue<>();
        boolean[][]visited = new boolean[N][M];
        visited[0][0] = true;
        pq.offer(new Node(0,0,0));
        int answer = 0;
        while(!pq.isEmpty()){
            Node cur = pq.poll();
            int i = cur.i;int j =cur.j; int cnt = cur.cnt;
            if(i==N-1 && j==M-1){
                answer = cnt;
                break;
            }
            for(int d=0;d<4;d++){
                int ni = i + move[d][0];
                int nj = j + move[d][1];
                if(ni<0||nj<0||N-1<ni||M-1<nj) continue;
                if(visited[ni][nj]) continue;
                visited[ni][nj] = true;
                int tmp = cnt;
                if(map[ni][nj]==1) tmp++;
                pq.offer(new Node(ni,nj,tmp));
            }
        }
        System.out.println(answer);
    }
}

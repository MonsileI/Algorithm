package 전체문제2026.December.Seventeenth;

import java.util.*;
import java.io.*;
public class BJ_17940_지하철_Gold_2 {

    static class Node implements Comparable<Node>{
        int to; int weight; int turn;

        public Node(int to, int turn,int weight) {
            this.to = to;
            this.turn = turn;
            this.weight = weight;
        }

        @Override
        public int compareTo(Node o) {
            return turn==o.turn ? weight - o.weight : turn - o.turn;
        }
    }
    static int N;
    static List<List<Node>> list;
    static int[]line;
    static int INF = 987654321;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        N = Integer.parseInt(st.nextToken());
        int G = Integer.parseInt(st.nextToken());
        line = new int[N];
        list = new ArrayList<>();
        for(int i=0;i<N;i++) list.add(new ArrayList<>());
        for(int i=0;i<N;i++) line[i] = Integer.parseInt(br.readLine());
        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine()," ");
            for(int j=0;j<N;j++){
                int num = Integer.parseInt(st.nextToken());
                if(i==j || num==0) continue;
                list.get(i).add(new Node(j,0,num));
                list.get(j).add(new Node(i,0,num));
            }
        }
        int[][]dist = dijk();
        System.out.println(dist[G][0]+" "+dist[G][1]);
    }
    static int[][] dijk(){
        PriorityQueue<Node> q= new PriorityQueue<>();
        int[][] dist = new int[N][2];

        for(int i=0;i<N;i++){
            dist[i][0] = INF;
            dist[i][1] = INF;
        }

        dist[0][0] = 0;
        dist[0][1] = 0;

        q.offer(new Node(0, 0, 0));

        while(!q.isEmpty()){
            Node cur = q.poll();

            if(dist[cur.to][0] < cur.turn) continue;
            if(dist[cur.to][0] == cur.turn &&
                    dist[cur.to][1] < cur.weight) continue;

            for(Node next : list.get(cur.to)){
                int l = line[next.to] != line[cur.to] ? 1 : 0;

                int nTurn = dist[cur.to][0] + l;
                int nWeight = dist[cur.to][1] + next.weight;

                if(dist[next.to][0] > nTurn ||
                        (dist[next.to][0] == nTurn &&
                                dist[next.to][1] > nWeight)){

                    dist[next.to][0] = nTurn;
                    dist[next.to][1] = nWeight;

                    q.offer(new Node(next.to,nTurn, nWeight));
                }
            }
        }

        return dist;
    }
}

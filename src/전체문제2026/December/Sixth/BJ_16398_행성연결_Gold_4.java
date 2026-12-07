package 전체문제2026.December.Sixth;

import java.util.*;
import java.io.*;
public class BJ_16398_행성연결_Gold_4 {
    static class Node implements Comparable<Node>{
        int from; int to; int weight;

        public Node(int from, int to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }

        @Override
        public int compareTo(Node o) {
            return weight - o.weight;
        }
    }
    static int N;
    static int[]parent;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        N = Integer.parseInt(br.readLine());
        parent = new int[N];
        for(int i=1;i<N;i++) parent[i] = i;
        PriorityQueue<Node> pq = new PriorityQueue<>();
        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine()," ");
            for(int j=0;j<N;j++){
                int weight = Integer.parseInt(st.nextToken());
                if(j<=i) continue;
                pq.offer(new Node(i,j,weight));
            }
        }
        int cnt = 0;
        long sum = 0;
        while(!pq.isEmpty()){
            Node cur = pq.poll();
            if(find(cur.from)!=find(cur.to)){
                sum += cur.weight;
                union(cur.from,cur.to);
                cnt++;
            }
            if(cnt==N-1) break;
        }
        System.out.println(sum);
    }
    static int find(int node){
        if(parent[node]==node) return node;
        return parent[node] = find(parent[node]);
    }
    static void union(int a, int b){
        int rootA = find(a); int rootB = find(b);
        if(rootA<rootB) parent[rootB] = rootA;
        else parent[rootA]= rootB;
    }
}

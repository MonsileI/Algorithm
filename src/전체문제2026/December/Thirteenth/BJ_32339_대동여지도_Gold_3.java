package 전체문제2026.December.Thirteenth;

import java.util.*;
import java.io.*;
public class BJ_32339_대동여지도_Gold_3 {

    static class Node implements Comparable<Node>{
        int from; int to; int weight; int type;


        public Node(int from, int to, int weight, int type) {
            this.from = from;
            this.to = to;
            this.weight = weight;
            this.type = type;
        }

        @Override
        public int compareTo(Node o) {
            return weight == o.weight ? priority[type] - priority[o.type] : weight - o.weight;
        }
    }
    static int N;
    static int[]parent;
    static int[]priority;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        priority = new int[3];
        st= new StringTokenizer(br.readLine()," ");
        for(int d=0;d<3;d++) {
            int num = Integer.parseInt(st.nextToken());
            priority[num] = d;
        }
        PriorityQueue<Node>pq = new PriorityQueue<>();
        for(int i=0;i<M;i++){
            st = new StringTokenizer(br.readLine()," ");
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            int t = Integer.parseInt(st.nextToken());
            pq.offer(new Node(a,b,w,t));
        }
        parent = new int[N+1];
        for(int i=1;i<=N;i++)parent[i] = i;
        int cnt = 0;
        int sum = 0;
        int[][] toWork = new int[3][2];
        while(!pq.isEmpty()){
            Node cur = pq.poll();
            if(find(cur.from)!=find(cur.to)){
                union(cur.from,cur.to);
                cnt++;
                sum += cur.weight;
                toWork[cur.type][0]++;
                toWork[cur.type][1] += cur.weight;

            }
            if(cnt==N-1) break;
        }
        System.out.println(sum);
        for(int i=0;i<3;i++){
            System.out.println(toWork[i][0]+" "+toWork[i][1]);
        }

    }
    static int find(int node){
        if(parent[node]==node) return node;
        return parent[node] = find(parent[node]);
    }
    static void union(int a,int b){
        int rootA = find(a);
        int rootB = find(b);
        if(rootA<rootB) parent[rootB] = rootA;
        else parent[rootA] = rootB;
    }
}
package 전체문제2026.December.Seventh;

import java.util.*;
import java.io.*;
public class BJ_1414_불우이웃돕기_Gold_3 {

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
        N = Integer.parseInt(br.readLine());
        parent = new int[N];
        for(int i=1;i<N;i++) parent[i] = i;
        PriorityQueue<Node> pq = new PriorityQueue<>();
        int sum = 0;
        for(int i=0;i<N;i++){
            String str = br.readLine();
            for(int j=0;j<N;j++){
                char ch = str.charAt(j);
                int num = 0;
                if(ch=='0'){
                    continue; //연결 안됨
                }
                if('a'<=ch && ch<='z'){
                    num = ch - 96;
                }
                if('A'<=ch && ch<='Z'){
                    num = ch - 38;
                }
                pq.offer(new Node(i,j,num));
                sum += num;
            }
        }
        int cnt = 0;
        int answer = 0;
        while(!pq.isEmpty()){
            Node cur = pq.poll();
            if(find(cur.from)!=find(cur.to)){
                cnt++;
                answer += cur.weight;
                union(cur.from,cur.to);
            }
            if(cnt==N-1) break;
        }
        if(cnt<N-1) System.out.println(-1);
        else System.out.println(sum - answer);
    }

    static void union(int a,int b){
        int rootA = find(a);
        int rootB = find(b);
        if(rootA<rootB) parent[rootB] = rootA;
        else parent[rootA] = rootB;
    }
    static int find(int node){
        if(parent[node]==node) return node;
        return parent[node] = find(parent[node]);
    }
}

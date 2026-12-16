package 전체문제2026.December.Fifteenth;

import java.util.*;
import java.io.*;
public class BJ_21773_가희와프로세스_Gold_5 {
    static class Node implements Comparable<Node>{
        int id;
        int t;
        int priority;

        public Node(int id, int t, int priority) {
            this.id = id;
            this.t = t;
            this.priority = priority;
        }

        @Override
        public int compareTo(Node o) {
            return priority == o.priority ? id - o.id : -(priority - o.priority);
        }
    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int T = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        PriorityQueue<Node> pq = new PriorityQueue<>();
        for(int i=0;i<N;i++){
            st=  new StringTokenizer(br.readLine()," ");
            int id = Integer.parseInt(st.nextToken());
            int t = Integer.parseInt(st.nextToken());
            int p = Integer.parseInt(st.nextToken());
            pq.offer(new Node(id,t,p));
        }
        StringBuilder sb= new StringBuilder();
        while(0<T && !pq.isEmpty()){
            Node cur = pq.poll();
            if(cur.t==0) continue;
            sb.append(cur.id+"\n");
            pq.offer(new Node(cur.id,cur.t-1,cur.priority-1));
            T--;
        }
        System.out.println(sb.toString());
    }
}

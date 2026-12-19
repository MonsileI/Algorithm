package 전체문제2026.December.Eighteenth;

import java.util.*;
import java.io.*;
public class BJ_9694_무엇을아느냐가아니라누구를아느냐가문제이다_Gold_3 {

    static class Node implements Comparable<Node>{
        int to; int weight;

        public Node(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }

        @Override
        public int compareTo(Node o) {
            return weight - o.weight;
        }
    }

    static int N;
    static List<List<Node>> list;
    static int[]prev;
    static int INF= 987654321;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb= new StringBuilder();
        int TC = Integer.parseInt(br.readLine());
        for(int t=1;t<=TC;t++){
            st = new StringTokenizer(br.readLine());
            int M = Integer.parseInt(st.nextToken());
            N = Integer.parseInt(st.nextToken());
            list = new ArrayList<>();
            prev = new int[N];
            for(int i=0;i<N;i++) list.add(new ArrayList<>());
            for(int i=0;i<M;i++){
                st= new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken());
                int b = Integer.parseInt(st.nextToken());
                int w = Integer.parseInt(st.nextToken());
                list.get(a).add(new Node(b,w));
                list.get(b).add(new Node(a,w));
            }
            int[]dist = dijk();
            sb.append("Case #").append(t+": ");
            if(dist[N-1]==INF){
                sb.append(-1);
            }else{
                int node = N-1;
                Stack<Integer> stack = new Stack<>();
                while(node!=0){
                    stack.push(node);
                    node = prev[node];
                }
                sb.append(0+" ");
                while(!stack.isEmpty()){
                    sb.append(stack.pop()+" ");
                }
            }
            sb.append("\n");
        }
        System.out.println(sb.toString());
    }
    static int[]dijk(){
        PriorityQueue<Node> pq = new PriorityQueue<>();
        int[]dist = new int[N];
        Arrays.fill(dist,INF);
        dist[0] = 0;
        pq.offer(new Node(0,0));
        while(!pq.isEmpty()){
            Node cur = pq.poll();
            if(dist[cur.to]<cur.weight) continue;
            for(Node next : list.get(cur.to)){
                if(dist[next.to] > dist[cur.to] + next.weight){
                    dist[next.to] = dist[cur.to] + next.weight;
                    prev[next.to] = cur.to;
                    pq.offer(new Node(next.to,dist[next.to]));
                }
            }
        }
        return dist;
    }
}

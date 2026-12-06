package 전체문제2026.December.Fifth;

import java.util.*;
import java.io.*;
public class BJ_2623_음악프로그램_Gold_3 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int [] depth = new int[N+1];
        List<List<Integer>> list = new ArrayList<>();
        for(int i=0;i<=N;i++) list.add(new ArrayList<>());
        for(int i=0;i<M;i++){
            st = new StringTokenizer(br.readLine()," ");
            int num = Integer.parseInt(st.nextToken());
            int prev = Integer.parseInt(st.nextToken());
            for(int j=1;j<num;j++){
                int cur = Integer.parseInt(st.nextToken());
                list.get(prev).add(cur);
                depth[cur]++;
                prev = cur;
            }
        }
        Queue<Integer> q= new ArrayDeque<>();
        for(int i=1;i<=N;i++) {
            if(depth[i]==0) q.offer(i);
        }
        StringBuilder sb = new StringBuilder();
        int cnt = 0;
        while(!q.isEmpty()){
            int cur = q.poll();
            sb.append(cur).append("\n");
            cnt++;
            for(int next : list.get(cur)){
                depth[next]--;
                if(depth[next]==0){
                    q.offer(next);
                }
            }
        }
        if(cnt<N) System.out.println(0);
        else System.out.println(sb.toString());
    }
}

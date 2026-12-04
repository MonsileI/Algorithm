package 전체문제2026.December.Third;

import java.util.*;
import java.io.*;
public class BJ_32069_가로등_Gold_4 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        long L = Long.parseLong(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        Queue<long[]> q = new ArrayDeque<>();
        StringBuilder sb=  new StringBuilder();
        Set<Long> set = new HashSet<>();
        st = new StringTokenizer(br.readLine()," ");
        //처음에만 양쪽, 다음엔 같은 방향
        List<Long> lights = new ArrayList<>();

        // 1. 가로등 위치 전부 등록
        for(int i=0;i<N;i++){
            long num = Long.parseLong(st.nextToken());
            lights.add(num);
            set.add(num);
        }
         // 2. 가로등 거리 0 출력
        for(int i=0;i<N;i++){
            sb.append(0).append("\n");
            K--;
            if(K<=0) break;
        }
        // 3. 양옆 좌표 큐에 등록
        for(long num : lights){
            if(num<L && !set.contains(num+1)){
                set.add(num+1);
                q.offer(new long[]{num+1,1,1});
            }

            if(0<num && !set.contains(num-1)){
                set.add(num-1);
                q.offer(new long[]{num-1,1,-1});
            }
        }
        while(!q.isEmpty() && 0<K){
            long [] cur = q.poll();
            long number = cur[0]; long range = cur[1]; long dir = cur[2];
            sb.append(range+"\n");
            K--;
            if(K<=0) break;
            if(dir==1) number += 1;
            else number -= 1;
            if(L<number) continue;
            if(number<0) continue;
            if(!set.contains(number)){
                set.add(number);
                q.offer(new long[]{number,range+1,dir});

            }
        }
        System.out.println(sb.toString());
    }
}

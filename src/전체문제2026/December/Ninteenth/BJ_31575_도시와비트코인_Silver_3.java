package 전체문제2026.December.Ninteenth;
import java.util.*;
import java.io.*;
public class BJ_31575_도시와비트코인_Silver_3 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int[][]move = {{0,1},{1,0}};
        int M = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        int[][]map = new int[N][M];
        boolean[][]visited = new boolean[N][M];
        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine()," ");
            for(int j=0;j<M;j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        Queue<int[]> q= new ArrayDeque<>();
        q.offer(new int[]{0,0});
        visited[0][0] = true;
        boolean flag = false;
        while(!q.isEmpty()){
            int[]c = q.poll();
            int i = c[0];int j = c[1];
            if(i==N-1 && j==M-1){
                flag = true;
                break;
            }
            for(int d=0;d<2;d++){
                int ni = i + move[d][0];
                int nj = j + move[d][1];
                if(ni<0||nj<0||N-1<ni||M-1<nj) continue;
                if(visited[ni][nj]) continue;
                if(map[ni][nj]==0) continue;
                visited[ni][nj] = true;
                q.offer(new int[]{ni,nj});
            }
        }
        System.out.println(flag ? "Yes" : "No");
    }
}

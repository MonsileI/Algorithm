package 전체문제2026.December.Eleventh;

import java.util.*;
import java.io.*;
public class BJ_33578_누가이름안적고나갔어_Gold_3 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int[][]move = {{-1,0},{0,1},{1,0},{0,-1}};
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        char[][]map = new char[N][M];
        int si = 0; int sj = 0;
        int ji = 0; int jj = 0;
        List<int[]> list = new ArrayList<>();
        for(int i=0;i<N;i++){
            String str = br.readLine();
            for(int j=0;j<M;j++){
                map[i][j] = str.charAt(j);
                if(map[i][j]=='S'){
                    si = i; sj = j;
                    map[i][j] = '.';
                }
                if(map[i][j]=='J'){
                    ji = i; jj = j;
                    map[i][j] = '.';
                }
                if(map[i][j]=='T'){
                    list.add(new int[]{i,j});
                    map[i][j] = '.';
                }
            }
        }
        int INF = 987654321;
        int[][]distSeungchan = new int[N][M];
        for(int i=0;i<N;i++) Arrays.fill(distSeungchan[i],INF);
        distSeungchan[si][sj] = 0;
        Queue<int[]> q= new ArrayDeque<>();
        q.offer(new int[]{si,sj,0});
        while(!q.isEmpty()){
            int[]c = q.poll();
            int i = c[0]; int j = c[1]; int cnt = c[2];
            for(int d=0;d<4;d++){
                int ni = i + move[d][0];
                int nj = j + move[d][1];
                if(ni<0||nj<0||N-1<ni||M-1<nj) continue;
                if(map[ni][nj]=='#') continue;
                if(distSeungchan[ni][nj] > (cnt+1)){
                    distSeungchan[ni][nj] = (cnt+1);
                    q.offer(new int[]{ni,nj,cnt+1});
                }
            }
        }
        int[][]distJinwoo = new int[N][M];
        for(int i=0;i<N;i++) Arrays.fill(distJinwoo[i],INF);
        distJinwoo[ji][jj] = 0;
        q= new ArrayDeque<>();
        q.offer(new int[]{ji,jj,0});
        while(!q.isEmpty()){
            int[]c = q.poll();
            int i = c[0]; int j = c[1]; int cnt = c[2];
            for(int d=0;d<4;d++){
                int ni = i + move[d][0];
                int nj = j + move[d][1];
                if(ni<0||nj<0||N-1<ni||M-1<nj) continue;
                if(map[ni][nj]=='#') continue;
                if(distJinwoo[ni][nj] > (cnt+2)){
                    distJinwoo[ni][nj] = (cnt+2);
                    q.offer(new int[]{ni,nj,cnt+2});
                }
            }
        }
        int answer = distJinwoo[si][sj]; //직접찾아가는경우
        for(int [] t : list){
            int i = t[0]; int j = t[1];
            int range = distJinwoo[i][j] + distSeungchan[i][j];
            answer = Math.min(answer,range);
        }
        System.out.println(answer== INF ? -1 : answer);
    }
}

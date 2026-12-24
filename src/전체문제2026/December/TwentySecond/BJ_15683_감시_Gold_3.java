package 전체문제2026.December.TwentySecond;

import java.util.*;
import java.io.*;
public class BJ_15683_감시_Gold_3 {

    // 1. 하나 2. 반대방향 3.직각 4.3방향 5. 4방향
    // 1, 2, 3, 4, 방향설정, 5는 그대로
    // CCTV는 CCTV를 통과할 수 있다.
    // #벽은 통과하지 못한다.
    // 사각지대의 최솟값
    // 1 -> 0 1 2 3 , 2 -> [0,2] [1,3] 3 -> [0,1] [1,2] [2,3] [3,0] 4-> [3,0,1] [0,1,2] [1,2,3] [2,3,0]
    static int N, M;
    static int[][]map;
    static List<int[]> cctv;
    static int size;
    static int[][]move = {{-1,0},{0,1},{1,0},{0,-1}};
    static int[]tmp;
    static int[][][]cctvMove = {{},{{0},{1},{2},{3}},{{0,2},{1,3}},{{0,1},{1,2},{2,3},{3,0}},{{3,0,1},{0,1,2},{1,2,3},{2,3,0}}};
    static int answer;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        map = new int[N][M];
        cctv = new ArrayList<>();
        Queue<int[]> q = new ArrayDeque<>();
        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine()," ");
            for(int j=0;j<M;j++){
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j]==5) {
                    for(int d=0;d<4;d++) {
                        q.offer(new int[]{i, j, d});
                    }
                }
                if(1<=map[i][j] && map[i][j]<=4){
                    cctv.add(new int[]{i,j,map[i][j]});
                }
            }
        }
        while(!q.isEmpty()){
            int[]c = q.poll();
            int i = c[0]; int j = c[1]; int d = c[2];
            int ni = i + move[d][0];
            int nj = j + move[d][1];
            if(!checkRange(ni,nj)) continue;
            if(map[ni][nj]==6) continue;
            map[ni][nj] = 9; //감시됨
            q.offer(new int[]{ni,nj,d});
        }
        answer = Integer.MAX_VALUE;
        size = cctv.size();
        tmp = new int[size];
        comb(0,0);
        System.out.println(answer);
    }

    static  void calc(){
        int[][]tmpMap = new int[N][M];
        for(int i=0;i<N;i++){
            for(int j=0;j<M;j++){
                tmpMap[i][j] = map[i][j];
            }
        }
        Queue<int[]> q= new ArrayDeque<>();
        for(int t=0;t<size;t++){
            int turn = tmp[t];
            int []node = cctv.get(t);
            int y = node[0]; int x = node[1]; int type = node[2];
            int[]execute = cctvMove[type][turn];
            for(int c=0;c<execute.length;c++){
                q.offer(new int[]{y,x,execute[c]});
            }
            while(!q.isEmpty()){
                int[]c = q.poll();
                int i = c[0]; int j = c[1]; int d = c[2];
                int ni = i + move[d][0];
                int nj = j + move[d][1];
                if(!checkRange(ni,nj)) continue;
                if(tmpMap[ni][nj]==6) continue;
                if(tmpMap[ni][nj]==0) tmpMap[ni][nj] = 9; //감시됨
                q.offer(new int[]{ni,nj,d});
            }
        }
        int sum = 0;
        for(int i=0;i<N;i++){
            for(int j=0;j<M;j++){
                if(tmpMap[i][j]==0) sum++;
                if(answer<=sum) return;
            }
        }
        answer = sum;
    }
    static void comb(int start,int depth){
        if(depth==size){
            calc();
            return;
        }
        for(int i=start;i<size;i++){
            //상우하좌
            int lastIdx = 4;
            if(cctv.get(i)[2]==2) lastIdx = 2; // 2면 두 방향만 감시
            for(int d=0;d<lastIdx;d++){
                tmp[depth] = d;
                comb(i+1,depth+1);
            }
        }
    }
    static boolean checkRange(int i,int j){
        if(i<0||j<0||N-1<i||M-1<j) return false;
        return true;
    }
}

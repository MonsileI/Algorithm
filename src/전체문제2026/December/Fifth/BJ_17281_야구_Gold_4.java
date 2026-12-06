package 전체문제2026.December.Fifth;

import java.util.*;
import java.io.*;
public class BJ_17281_야구_Gold_4 {
    static int Ining;
    static int N;
    static boolean[]visited;
    static int[][]score;
    static int[]tmp;
    static int answer;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Ining = Integer.parseInt(br.readLine());
        StringTokenizer st = null;
        N = 9;
        score = new int[Ining][N];
        for(int i=0;i<Ining;i++){
            st = new StringTokenizer(br.readLine()," ");
           for(int j=0;j<N;j++){
               score[i][j] = Integer.parseInt(st.nextToken());
           }
        }
        N = 9;
        visited = new boolean[N];
        tmp = new int[N];
        visited[0] = true;
        // 1번 선수는 4번 타자
        // i는 선수, depth 는 자리
        perm(0);
        System.out.println(answer);
    }
    static void calc(){
        int playerIdx = 0;
        int total = 0;
        boolean[]base = new boolean[3]; //1루 2루 3루
        for(int n=0;n<Ining;n++){
            int out = 0;
            base = new boolean[3];
            while(true){
                if(playerIdx==9) playerIdx = 0;
                int p = score[n][tmp[playerIdx]];
                if(p==0) {
                    out++;
                    playerIdx++;
                    if(3<=out) break;
                    continue;
                }
                //안타 이상인데 3루에 있으면 전부 + 점수
                if(base[2]){
                    base[2] = false;
                    total++;
                }
                //2루에 사람있음
                if(base[1]){
                    if(1<p) total++;
                    else base[2] = true;
                    base[1] = false;
                }
                //1루에 사람있음
                if(base[0]){
                    if(2<p) total++;
                    else if(1<p) base[2] = true;
                    else base[1] = true;
                    base[0] = false;
                }
                if(p==4) total++;
                else base[p-1] = true;
                playerIdx++;
            }
        }
        answer=  Math.max(answer,total);
    }
    static void perm(int depth){
        if(depth==N){
            calc();
            return;
        }
        if(depth==3) depth++;
        //0번 선수는 4번 타자
        for(int i=0;i<N;i++){
            if(!visited[i]){
                visited[i] = true;
                tmp[depth] = i;
                perm(depth+1);
                visited[i] = false;
            }
        }
    }
}

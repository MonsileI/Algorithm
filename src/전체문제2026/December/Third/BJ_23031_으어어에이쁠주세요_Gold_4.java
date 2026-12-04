package 전체문제2026.December.Third;

import java.util.*;
import java.io.*;
public class BJ_23031_으어어에이쁠주세요_Gold_4 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[][]move = {{-1,0},{0,1},{1,0},{0,-1}};
        int[][]lightMove = {{-1,0},{-1,1},{0,1},{1,1},{1,0},{1,-1},{0,-1},{-1,-1}};
        int N = Integer.parseInt(br.readLine());
        char[]command = br.readLine().toCharArray();
        char[][]map = new char[N][N];
        Queue<int[]> zombie = new ArrayDeque<>();
        for(int i=0;i<N;i++){
            String str = br.readLine();
            for(int j=0;j<N;j++){
                map[i][j] = str.charAt(j);
                if(map[i][j]=='Z'){
                    zombie.offer(new int[]{i,j,2});
                    map[i][j] = '0';
                }
            }
        }
        boolean [][]light = new boolean[N][N];
        boolean flag = true;
        int si =0; int sj =0; int sd = 2;
        OuterLoop:
        for(int c=0;c<command.length;c++){
            char order = command[c];
            //나 이동
            switch (order){
                case 'F':
                    int ni = si + move[sd][0];
                    int nj = sj + move[sd][1];
                    if(0<=ni&&0<=nj&&ni<N&&nj<N){
                        si = ni;
                        sj = nj;
                    }
                    break;
                case 'L':
                    sd = (sd+3)%4;
                    break;
                case 'R':
                    sd = (sd+1)%4;
                    break;
            }
            if(map[si][sj]=='S'){
                light[si][sj] = true;
                for(int d=0;d<8;d++){
                    int ni = si + lightMove[d][0];
                    int nj = sj + lightMove[d][1];
                    if(ni<0||nj<0||N-1<ni||N-1<nj) continue;
                    light[ni][nj] = true;
                }
            }
            //좀비 이동
            int qSize = zombie.size();
            for(int t=0;t<qSize;t++){
                int[] z = zombie.poll();
                int i = z[0]; int j = z[1]; int d= z[2];
                if(i==si && j==sj && !light[i][j]){
                    flag= false;
                    break OuterLoop;
                }
                int ni = i + move[d][0];
                int nj = j + move[d][1];
                if(ni<0||nj<0||N-1<ni||N-1<nj){
                    d = (d+2)%4;
                }else{
                    i = ni; j = nj;
                }
                // 이동 후 충돌 검사
                if(i==si && j==sj && !light[i][j]){
                    flag = false;
                    break OuterLoop;
                }

                zombie.offer(new int[]{i,j,d});
            }
        }
        if(flag) System.out.println("Phew...");
        else System.out.println("Aaaaaah!");
    }
}

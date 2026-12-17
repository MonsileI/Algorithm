package 전체문제2026.December.Sixteenth;

import java.util.*;
import java.io.*;
public class BJ_34557_횃불이의모험_Gold_4 {
    static int[][]move ={{-1,0},{0,-1},{1,0},{0,1}}; //위 왼쪽 아래 오른쪽
    static int N;
    static int[][]map;
    static int si,sj;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        map = new int[N][N];
        si = 0; sj = 0;
        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine()," ");
            for(int j=0;j<N;j++){
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j]==2){
                    si = i; sj = j;
                    map[i][j] = 0;
                }
            }
        }
        int[] event = new int[4];
        for(int i=0;i<4;i++){
            String key = br.readLine();
            switch (key){
                case "Down": event[i] = 0;
                    break;
                case "Stay": event[i] = 1;
                    break;
                case "Up":   event[i]= 2;
                    break;
            }
        }
        int[]order = new int[M];
        String str = br.readLine();
        for(int i=0;i<M;i++){
            char ch = str.charAt(i);
            int change = 0;
            switch (ch){
                case 'W': change = 0;
                break;
                case 'A': change = 1;
                break;
                case 'S': change = 2;
                break;
                case 'D': change = 3;
            }
            order[i] = change;
        }
        int before = order[0];
        if(event[before]==0) {
           calc(before);
        }
        for(int q=1;q<M;q++){
            int query = order[q];
            //Down -> 직전에 안눌렸는데 지금 눌렸을 때,
            //Stay -> 직전에 눌리고 지금도 눌렸을 때,
            //Up -> 직전에 눌렸는데 지금 안눌렸을 때,
            if(before==query){
                //stay
                if(event[query]==1){
                   calc(query);
                }
            }else{
                //WASD 순서대로 진행
                if(query<before){
                    //Down -> query가 바뀌어야됨
                    if(event[query]==0){
                        calc(query);
                    }
                    //Up -> before가 바뀌어야됨
                    if(event[before]==2){
                        calc(before);
                    }
                }else{
                    //Up -> before가 바뀌어야됨
                    if(event[before]==2){
                        calc(before);
                    }
                    //Down -> query가 바뀌어야됨
                    if(event[query]==0){
                        calc(query);
                    }
                }
            }
            before = query;
        }
        System.out.println((si+1)+" "+(sj+1));
    }
    static void calc(int d){
        int ni = si + move[d][0];
        int nj = sj + move[d][1];
        if(rangeCheck(ni,nj)){
            if(map[ni][nj]==0) {
                si = ni;
                sj = nj;
            }
        }
    }
    static boolean rangeCheck(int i, int j){
        if(i<0||j<0||N-1<i||N-1<j) return false;
        return true;
    }
}

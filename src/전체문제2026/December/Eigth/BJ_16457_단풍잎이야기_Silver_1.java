package 전체문제2026.December.Eigth;

import java.util.*;
import java.io.*;
public class BJ_16457_단풍잎이야기_Silver_1 {
    static  int N;
    static int M;
    static int K;
    static int answer;
    static int[]tmp;
    static int[][]quest;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        N = Integer.parseInt(st.nextToken()); // 키의 개수
        M = Integer.parseInt(st.nextToken()); // 퀘스트 개수
        K = Integer.parseInt(st.nextToken()); // 퀘스트 당 스킬 수
        quest = new int[M][K];
        for(int i=0;i<M;i++){
            st =new StringTokenizer(br.readLine()," ");
            for(int j=0;j<K;j++){
                quest[i][j] = Integer.parseInt(st.nextToken())-1;
            }
        }
        tmp = new int[N];
        comb(0,0);
        System.out.println(answer);
    }
    static void calc(){
        boolean[]canDoIt = new boolean[N*2];
        for(int i=0;i<N;i++) canDoIt[tmp[i]] = true;
        int cnt = 0;
        for(int i=0;i<M;i++){
            boolean flag = true;
            for(int j=0;j<K;j++){
                if(!canDoIt[quest[i][j]]){
                    flag=  false;
                    break;
                }
            }
            if(flag) cnt++;
        }
        answer = Math.max(answer,cnt);
    };
    static void comb(int start,int depth){
        if(depth==N){
            calc();
            return;
        }
        for(int i=start;i<N*2;i++){
            tmp[depth] = i;
            comb(i+1,depth+1);
        }
    }

}

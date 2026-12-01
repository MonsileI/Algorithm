package 전체문제2026.December.First;

import java.util.*;
import java.io.*;
public class BJ_32133_가위바위보_Gold_5 {
    static int N,M;
    static int minRound;
    static char[][]arr;
    static int minUnit;
    static boolean[]isDead;
    static char[]RSP;
    static String answer;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        minUnit = Integer.parseInt(st.nextToken());
        arr = new char[N][M];
        minRound = Integer.MAX_VALUE;
        isDead = new boolean[N];
        RSP  =new char[M];
        for(int i=0;i<N;i++){
            arr[i] = br.readLine().toCharArray();
        }
        dfs(N,0);
        if(minRound==Integer.MAX_VALUE) System.out.println(-1);
        else{
            System.out.println(minRound);
            System.out.println(answer);
        }
    }
    static void dfs(int unit, int round){
        if(minRound<=round) return;
        if(unit<1) return;
        if(unit<=minUnit){
            minRound = round;
            answer = "";
            for(int i=0;i<round;i++)  answer += RSP[i];
            return;
        }
        if(M-1<round) return;
        //R
        calc(unit,'R',round);
        //S
        calc(unit,'S',round);
        //P
        calc(unit,'P',round);

    }
    static void calc(int unit,char ch,int round){
        //R일땐 P만
        //S일땐 R만
        //P일땐 S만 살아남음
        char other = 'X';
        switch (ch){
            case 'R' : other = 'P';
            break;
            case 'S' : other ='R';
            break;
            case 'P' : other = 'S';
            break;
        }
        RSP[round] = ch;
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<N;i++){
            if(isDead[i]) continue;
            if(arr[i][round]!=other) {
                list.add(i);
                isDead[i] = true;
            }
        }
        dfs(unit-list.size(),round+1);
        for(int i=0;i<list.size();i++){
            isDead[list.get(i)] = false;
        }
        RSP[round] = 'X';
    }
}

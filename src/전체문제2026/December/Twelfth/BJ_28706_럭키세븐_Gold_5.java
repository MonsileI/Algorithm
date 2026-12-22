package 전체문제2026.December.Twelfth;

import java.util.*;
import java.io.*;
public class BJ_28706_럭키세븐_Gold_5 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int TC = Integer.parseInt(br.readLine());
        //7의 배수를 만든 다음에는 *만 선택하면 됨

        StringBuilder sb=  new StringBuilder();
        StringTokenizer st = null;
        while(0<TC){
            int N = Integer.parseInt(br.readLine());
            boolean[][]dp = new boolean[N+1][7];
            dp[0][1] = true;
            for(int i=1;i<=N;i++){
                st = new StringTokenizer(br.readLine()," ");
                char fOp = st.nextToken().charAt(0);
                int fNum = Integer.parseInt(st.nextToken());
                char sOp = st.nextToken().charAt(0);
                int sNum = Integer.parseInt(st.nextToken());
                for(int j=0;j<7;j++){
                    if(dp[i-1][j]){
                        int f = calc(j,fNum,fOp);
                        int s = calc(j,sNum,sOp);
                        dp[i][f] = true;
                        dp[i][s] = true;
                    }
                }
            }

            boolean flag = false;
            if(dp[N][0]) flag = true;
            if(flag) sb.append("LUCKY");
            else sb.append("UNLUCKY");
            sb.append("\n");
            TC--;
        }
        System.out.println(sb.toString());

    }
    static int calc(int originNum, int num,char op){
        int modNum = -1;
        switch (op){
            case '+' : modNum = (originNum + num)%7;
            break;
            case '*' : modNum = (originNum * num)%7;
            break;
        }
        return modNum;
    }
}
package 전체문제2026.November.Twenteenth;

import java.util.*;
import java.io.*;
public class BJ_3758_KCPC_Silver_2 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int TC = Integer.parseInt(br.readLine());
        StringBuilder sb= new StringBuilder();
        StringTokenizer st = null;
        while(0<TC){
            st = new StringTokenizer(br.readLine()," ");
            int N = Integer.parseInt(st.nextToken()); //팀 개수
            int K = Integer.parseInt(st.nextToken()); //문제 개수
            int ID = Integer.parseInt(st.nextToken())-1; //우리팀 ID
            int Q = Integer.parseInt(st.nextToken()); // 쿼리개수
            int []teamCnt = new int[N];
            int [][] total = new int[N][2];
            int [] lastSubmit = new int[N];
            int [][] problem = new int[N][K];
            for(int i=0;i<Q;i++){
                st= new StringTokenizer(br.readLine()," ");
                int team = Integer.parseInt(st.nextToken())-1;
                int quize = Integer.parseInt(st.nextToken())-1;
                int score = Integer.parseInt(st.nextToken());
                teamCnt[team]++;
                lastSubmit[team] = i;
                problem[team][quize] = Math.max(problem[team][quize],score);
            }
            for(int i=0;i<N;i++){
                for(int j=0;j<K;j++){
                    total[i][1] += problem[i][j];
                }
                total[i][0] = i;
            }

            Arrays.sort(total,(o1,o2)->o1[1] == o2[1] ? teamCnt[o1[0]] == teamCnt[o2[0]] ? lastSubmit[o1[0]] - lastSubmit[o2[0]] : teamCnt[o1[0]] - teamCnt[o2[0]] : -(o1[1] - o2[1]));
            int answer = 0;
            for(int i=0;i<N;i++){
                if(total[i][0]==ID){
                    answer = (i+1);
                    break;
                }
            }
            sb.append(answer+"\n");
            TC--;
        }
        System.out.println(sb.toString());
    }
}

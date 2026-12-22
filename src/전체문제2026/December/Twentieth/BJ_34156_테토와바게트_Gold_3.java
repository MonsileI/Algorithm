package 전체문제2026.December.Twentieth;

import java.util.*;
import java.io.*;
public class BJ_34156_테토와바게트_Gold_3 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = null;
        int[][]arr = new int[N][2];
        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine()," ");
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(arr,(o1,o2) -> o1[0] == o2[0] ? -(o1[1] - o2[1]) : o1[0] - o2[0]);
        boolean [] isDead = new boolean[N];
        int max = arr[0][1];
        for(int i=1;i<N;i++){
            if(arr[i][1] <= max){
                isDead[i] = true;
            }
            max = Math.max(max,arr[i][1]);
        }
        List<int[]> list = new ArrayList<>();
        for(int i=0;i<N;i++){
            if(!isDead[i]){
                list.add(arr[i]);
            }
        }

        list.sort((o1,o2) -> Integer.compare(o1[1],o2[1]));

        int answer = 0;
        int lastCut = -1;

        for(int[] a : list){
            if(lastCut <= a[0]){
                lastCut = a[1] - 1;
                answer++;
            }
        }

        System.out.println(answer);
    }
}

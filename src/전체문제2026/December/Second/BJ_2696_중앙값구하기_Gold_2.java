package 전체문제2026.December.Second;

import java.util.*;
import java.io.*;
public class BJ_2696_중앙값구하기_Gold_2 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        StringBuilder sb=  new StringBuilder();
        int TC = Integer.parseInt(br.readLine());
        while(0<TC){
            int N = Integer.parseInt(br.readLine());
            PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder());
            PriorityQueue<Integer> min = new PriorityQueue<>();
            sb.append(((N/2)+1)+"\n");
            for(int i=0;i<N;i++){
                if(i%10==0) st=  new StringTokenizer(br.readLine()," ");
                int num = Integer.parseInt(st.nextToken());
                if(max.isEmpty()){
                    max.offer(num);
                }else{
                    if(min.size() < max.size()){
                        int mValue = max.poll();
                        if(num<mValue){
                            max.offer(num);
                            min.offer(mValue);
                        } else{
                            max.offer(mValue);
                            min.offer(num);
                        }
                    }else{
                        if(min.peek()<num){
                            min.offer(num);
                            max.offer(min.poll());
                        }else{
                            max.offer(num);
                        }
                    }

                }
                if(i%20==0 && i!=0) sb.append("\n");
                if(i%2==0) {
                    sb.append(max.peek()+" ");
                }
            }
            sb.append("\n");
            TC--;
        }
        System.out.println(sb.toString());
    }
}

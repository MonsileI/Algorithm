package 전체문제2026.December.Seventeenth;

import java.util.*;
import java.io.*;
public class BJ_15809_전국시대_Gold_3 {
    static int [] parent;
    static int [] population;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        parent = new int[N+1];
        population = new int[N+1];
        for(int i=1;i<=N;i++) {
            parent[i] = i;
            population[i] = Integer.parseInt(br.readLine());
        }
        for(int i=0;i<M;i++){
            st = new StringTokenizer(br.readLine()," ");
            int act = Integer.parseInt(st.nextToken());
            int a = Integer.parseInt(st.nextToken());
            int b=  Integer.parseInt(st.nextToken());
            if(act==1){
                union(a,b);
            }else{
                int rootA = find(a);
                int rootB = find(b);
                if(population[rootA]==population[rootB]){
                    population[rootA] = population[rootB] = 0;
                }
                if(population[rootA]<population[rootB]){
                    population[rootB] -= population[rootA];
                    population[rootA] = 0;
                    parent[rootA] = rootB;
                }
                if(population[rootB]<population[rootA]){
                    population[rootA] -= population[rootB];
                    population[rootB] = 0;
                    parent[rootB] = rootA;

                }
            }
        }
        int answer = 0;
        StringBuilder sb= new StringBuilder();
        List<Integer> answerList = new ArrayList<>();
        for(int i=1;i<=N;i++){
            if(population[i]!=0) {
                answer++;
                answerList.add(population[i]);
            }
        }
        Collections.sort(answerList);
        for(int num : answerList) sb.append(num+" ");
        System.out.println(answer);
        System.out.println(sb.toString());
    }
    static int find(int node){
        if(parent[node]==node) return node;
        return parent[node] = find(parent[node]);
    }
    static void union(int a,int b){
        int rootA = find(a);
        int rootB = find(b);
        if(rootA<rootB) {
            parent[rootB] = rootA;
            population[rootA] += population[rootB];
            population[rootB] = 0;
        }
        else {
            parent[rootA] = rootB;
            population[rootB] += population[rootA];
            population[rootA] = 0 ;
        }
    }
}

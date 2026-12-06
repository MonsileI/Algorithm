package 전체문제2026.December.Fifth;

import java.util.*;
import java.io.*;
public class BJ16120_PPAP_Gold_4 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char[] arr = br.readLine().toCharArray();
        int N = arr.length;
        Stack<Character> stack = new Stack<>();
        char[]reversePPAP = {'P','A','P','P'};
        for(int i=0;i<N;i++){
            stack.push(arr[i]);
            if(4<=stack.size()){
                int size = stack.size();
                int idx = 0;
                boolean flag = true;
                for(int j=size-1;size-4<=j;j--){
                    if(stack.get(j)!=reversePPAP[idx++]){
                        flag = false;
                        break;
                    }
                }
                if(flag){
                    for(int j=0;j<4;j++) stack.pop();
                    stack.push('P');
                }
            }
        }
        if(stack.size()==1 && stack.peek()=='P') System.out.println("PPAP");
        else System.out.println("NP");
    }
}

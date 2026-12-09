package 전체문제2026.December.Eigth;

import java.util.*;
import java.io.*;
public class BJ_1141_접두사_Silver_1 {
    static class TrieNode {

        Map<Character,TrieNode> childNode = new HashMap<>();
        boolean flag = false;

        public void insertNode(String str){
            TrieNode trieNode = this;
            for(int i=0;i<str.length();i++){
                char ch = str.charAt(i);
                trieNode.childNode.putIfAbsent(ch, new TrieNode());
                trieNode = trieNode.childNode.get(ch);
            }
            trieNode.flag = true;
        }
        public boolean isContains(String str){
            TrieNode trieNode = this;
            for(int i=0;i<str.length();i++){
                char ch = str.charAt(i);
                trieNode = trieNode.childNode.get(ch);
                if(trieNode ==null) return false;
            }
            return !trieNode.childNode.isEmpty();
        }

    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N  = Integer.parseInt(br.readLine());
        Set<String> set = new HashSet<>();
        List<String> list = new ArrayList<>();
        TrieNode trieNode = new TrieNode();
        for(int i=0;i<N;i++) {
            String str = br.readLine();
            if(!set.contains(str)){
                set.add(str);
                list.add(str);
                trieNode.insertNode(str);
            }
        }
        int cnt = 0;
        for(String str : list){
            if(trieNode.isContains(str) == false) cnt++;
        }
        System.out.println(cnt);
    }
}

package 전체문제2026.December.Fourth;

import java.util.*;
import java.io.*;
public class BJ_20006_랭킹전대기열_Silver_2 {
    static class Node {
        int level;
        String nick;

        public Node(int level, String nick) {
            this.level = level;
            this.nick = nick;
        }
    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");
        StringBuilder sb=  new StringBuilder();
        int P = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        List<Integer> list = new ArrayList<>();
        List<List<Node>> answerList = new ArrayList<>();
        for(int i=0;i<P;i++){
            st = new StringTokenizer(br.readLine()," ");
            int level = Integer.parseInt(st.nextToken());
            String nick = st.nextToken();
            boolean flag = false;
            for(int j=0;j<list.size();j++){
                if(M<=answerList.get(j).size()) continue;
                int diffLevel = Math.abs(level-list.get(j));
                if(diffLevel<=10){
                    answerList.get(j).add(new Node(level,nick));
                    flag = true;
                    break;
                }
            }
            if(!flag){
                list.add(level);
                answerList.add(new ArrayList<>());
                answerList.get(answerList.size()-1).add(new Node(level,nick));
            }
        }
        for(int i=0;i<answerList.size();i++){
            Collections.sort(answerList.get(i),((o1, o2) -> o1.nick.compareTo(o2.nick)));
            List<Node> tmp = answerList.get(i);
            if(M<=tmp.size()) sb.append("Started!\n");
            else sb.append("Waiting!\n");
            for(Node node : tmp){
                sb.append(node.level+" "+node.nick+"\n");
            }
        }
        System.out.println(sb.toString());
    }
}

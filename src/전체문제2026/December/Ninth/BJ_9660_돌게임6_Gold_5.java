package 전체문제2026.December.Ninth;

import java.util.*;
import java.io.*;
public class BJ_9660_돌게임6_Gold_5 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long num = Long.parseLong(br.readLine());
        if (num % 7 == 0 || (num - 2) % 7 == 0) System.out.println("CY");
        else System.out.println("SK");
    }
}

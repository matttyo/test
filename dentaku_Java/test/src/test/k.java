package test;

import java.util.Arrays;

public class k {
    static int x = 1;

    public static void main(String[] args) {
        int[][] a = new int[2][];      // (A)
        a[0] = new int[1];
        a[1] = new int[3];

        a[0][0] += ++x;               // (B)
        a[1][1] = a[0].length;
        a[1][2] = x++ ;               // 修正：x++ に

        System.out.println(Arrays.toString(a[0]) 
                + ":" + Arrays.toString(a[1])); // (C)
    }
}
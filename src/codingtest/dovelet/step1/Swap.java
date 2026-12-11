package codingtest.dovelet.step1;

import java.io.*;
import java.util.*;

public class Swap {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());
        int temp = x;
        x = y;
        y = temp;

        System.out.println(x + " " + y);
    }
}

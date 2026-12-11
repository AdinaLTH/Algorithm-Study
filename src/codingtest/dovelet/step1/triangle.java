package codingtest.dovelet.step1;

import java.io.*;
import java.util.*;

public class triangle {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int b = Integer.parseInt(st.nextToken());
        int h = Integer.parseInt(st.nextToken());

        System.out.printf("%.2f", b * h / 2.0);
    }
}

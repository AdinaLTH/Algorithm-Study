package codingtest.dovelet.step1;

import java.io.*;
import java.util.*;

public class Average {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int sum = 0;

        for(int i = 0; i < 4; i++) {
            sum += Integer.parseInt(st.nextToken());
        }

        System.out.printf("%.2f", sum / 4.0);
    }
}

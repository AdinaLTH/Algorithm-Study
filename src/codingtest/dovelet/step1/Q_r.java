package codingtest.dovelet.step1;

import java.io.*;
import java.util.*;

public class Q_r {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int quotient = Integer.parseInt(st.nextToken());
        int remainder = Integer.parseInt(st.nextToken());

        System.out.printf("%d %d", quotient / remainder, quotient % remainder);
    }
}

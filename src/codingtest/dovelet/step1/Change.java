package codingtest.dovelet.step1;

import java.io.*;

public class Change {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int change = 1000 - Integer.parseInt(br.readLine());

        System.out.printf("%d %d %d", change / 100, change % 100 / 50, change % 100 % 50 / 10);
    }
}

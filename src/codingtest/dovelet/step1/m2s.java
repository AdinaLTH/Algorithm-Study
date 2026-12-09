package codingtest.dovelet.step1;

import java.io.*;

public class m2s {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int m = Integer.parseInt(br.readLine());

        System.out.printf("%d minutes is %d seconds.", m, m*60);
    }
}

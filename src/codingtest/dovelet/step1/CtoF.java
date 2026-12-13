package codingtest.dovelet.step1;

import java.io.*;

public class CtoF {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int celsius = Integer.parseInt(br.readLine());

        System.out.printf("%.1f", 9.0 / 5 * celsius + 32);
    }
}

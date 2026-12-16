package codingtest.dovelet.step1;

import java.io.*;

public class Three {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int num1 = Integer.parseInt(br.readLine());
        int num2 = Integer.parseInt(br.readLine());

        System.out.println(num1 * (num2 % 10));
        System.out.println(num1 * (num2 / 10 % 10));
        System.out.println(num1 * (num2 / 100));
        System.out.println(num1 * num2);
    }
}

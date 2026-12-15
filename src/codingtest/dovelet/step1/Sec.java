package codingtest.dovelet.step1;

import java.io.*;

public class Sec {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int second = Integer.parseInt(br.readLine());

        int days = second / 86400;
        int hours = second % 86400 / 3600;
        int minutes = second % 3600 / 60;
        int seconds = second % 60;

        System.out.printf("%d %d %d %d", days, hours, minutes, seconds);
    }
}

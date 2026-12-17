package codingtest.dovelet.step1;

import java.io.*;
import java.util.*;

public class Koi_watch {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int hour = Integer.parseInt(st.nextToken());
        int min = Integer.parseInt(st.nextToken());
        int sec = Integer.parseInt(st.nextToken());
        int time = Integer.parseInt(br.readLine());
        int result = (hour * 3600 + min * 60 + sec + time);

        System.out.printf("%d %d %d", result / 3600 % 24, result % 3600 / 60, result % 3600 % 60);
    }
}

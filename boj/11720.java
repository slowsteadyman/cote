import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());

        int a = Integer.parseInt(br.readLine());

        String s = br.readLine();

        int sum = 0;
        for (int i = 0; i < a; i++) {
            sum += s.charAt(i) - '0';
        }

        System.out.println(sum);
    }
}

// java Main.java < input.txt > output.txt
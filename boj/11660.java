import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[][] sumMatrix = new int[n + 1][n + 1];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                sumMatrix[i + 1][j + 1] = sumMatrix[i][j + 1]
                    + sumMatrix[i + 1][j]
                    - sumMatrix[i][j]
                    + Integer.parseInt(st.nextToken());
            }
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());

            int sum = sumMatrix[x2][y2] - sumMatrix[x1 - 1][y2] - sumMatrix[x2][y1 - 1] + sumMatrix[x1 - 1][y1 - 1];

            System.out.println(sum);
        }
    }
}

// java Main.java < input.txt > output.txt
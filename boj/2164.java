import java.io.*;
import java.util.*;

/**
 * <카드 게임>
 * n = 6이면 123456 -> 23456 -> 34562 -> 4562
 * 버리고 맨뒤로 보내고 무한 반복
 *
 * <sol>
 * 큐를 쓰면 될 것 같다
 */
public class Main {
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());

        Deque<Integer> queue = new ArrayDeque<>();

        for (int i = 1; i <= n; i++) {
            queue.offer(i);
        }

        while (queue.size() > 1) {
            queue.poll();
            queue.offer(queue.poll());
        }

        sb.append(queue.poll());

        /**
         * bw.flush는 필수
         */
        bw.write(sb.toString());
        bw.flush();
    }
}

// java Main.java < input.txt > output.txt/
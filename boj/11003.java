import java.io.*;
import java.util.*;

/**
 * <최솟값 찾기>
 * 저번에 한번 풀었었는데 풀이가 엄청 어려웠던 걸로 기억한다. 그래도 다시 해보자.
 * 일단 수가 추가될때마다 정렬을 돌리는건 시간복잡도가 매우 높을 것 같다. 왜냐하면 정렬을 500만번씩 슬라이딩 윈도우 수만큼 돌려야하기 때문이다.
 */
public class Main {
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        // int[] input = new int[n];
        Deque<int[]> deque = new ArrayDeque<>();

        st = new StringTokenizer(br.readLine());
        int init = Integer.parseInt(st.nextToken());
        sb.append(init).append(" ");
        deque.offer(new int[]{init, 1});

        for (int i = 2; i <= n; i++) {
            int newNum = Integer.parseInt(st.nextToken());

            while (!deque.isEmpty() && deque.peek()[1] + k <= i) {
                deque.poll();
            }

            while (!deque.isEmpty()) {
                int[] peekLast = deque.peekLast();

                if (peekLast[0] >= newNum) {
                    deque.pollLast();
                } else {
                    break;
                }
            }

            deque.offer(new int[]{newNum, i});
            sb.append(deque.peek()[0]).append(" ");
        }

        System.out.println(sb.toString());
    }
}

// java Main.java < input.txt > output.txt/
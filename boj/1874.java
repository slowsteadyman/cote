import java.io.*;
import java.util.*;

/**
 * <스택 수열>
 * 1부터 n까지 숫자가 차례대로 올때 스택을 이용해서 문제에서 주어진 수열의 순서를 만들 수 있냐는 문제다
 * 예를들어 312는 뒤져도 못만든다. 왜냐하면 1 저장 2 저장 3 출력인데 그다음이 2이기 때문이다.
 * 가장 쉬워 보이는 방법은 직관적으로 들어올때마다 처리하는 방법이다.
 * 그 숫자면 출력, 아니면 top을 보고 판단하기.
 */
public class Main {
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Deque<Integer> stack = new ArrayDeque<>();
        int curr = 0;

        for (int i = 1; i <= n; i++) {
            // stack 빈 경우
            if (stack.isEmpty()) {
                stack.push(i);
                sb.append("+\n");
                continue;
            }

            while (!stack.isEmpty() && stack.peek() == arr[curr]) {
                stack.pop();
                sb.append("-\n");
                curr++;
            }

            if (stack.isEmpty() || stack.peek() < i) {
                stack.push(i);
                sb.append("+\n");
            } else {
                sb = new StringBuilder().append("NO");
            }
        }

        while (!stack.isEmpty() && stack.peek() == arr[curr]) {
            stack.pop();
            sb.append("-\n");
            curr++;
        }

        if (curr != n) sb = new StringBuilder().append("NO");

        /**
         * bw.flush는 필수
         */
        bw.write(sb.toString());
        bw.flush();
    }
}

// java Main.java < input.txt > output.txt/
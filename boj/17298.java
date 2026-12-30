import java.io.*;
import java.util.*;

/**
 * <오큰수>
 * 오큰수를 쉽게 말해보면 자기 오른쪽에 있는 자기보다 큰 수들 중 가장 가까운 수이다.
 * 3은 5를 만나면 바로 5라고 할 수 있지만
 * 자기보다 작은 수가 계속 나오면 끝까지 봐야 -1인지 알 수 있다.
 * 그리고 3한테는 5지만 7한테는 5가 아니다. 각 수의 입장이 다르다는 것이다.
 * 가장 판단이 오래걸리는 케이스는 4 3 2 1 같은 케이스이다.
 * 모든 숫자의 오큰수가 끝까지 가야만 알 수 있기 때문이다.
 *
 * <sol>
 * 뭔가 큐를 쓰면 될 것 같은 느낌은 뭐지?
 */
public class Main {
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];
        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        // 뒤에서부터 들어오는데 자기보다 큰수가 있으면 걔가 답이고 작은수가있으면
        // 다 빼고 왜냐하면 어차피 자기가 이제 젤 앞에있는 큰수니까

        Deque<Integer> stack = new ArrayDeque<>();
        int[] result = new int[n];

        result[n - 1] = -1;

        for (int i = n - 1; i >= 0; i--) {
            int curr = arr[i];

            while (!stack.isEmpty() && curr >= stack.peek()) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                result[i] = -1;
                stack.push(curr);
            } else {
                result[i] = stack.peek();
                stack.push(curr);
            }
        }

        for (int res : result) {
            sb.append(res).append(" ");
        }

        /**
         * bw.flush는 필수
         */
        bw.write(sb.toString());
        bw.flush();
    }
}

// java Main.java < input.txt > output.txt/
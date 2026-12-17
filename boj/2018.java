import java.io.*;
import java.util.*;

/**
 * <투포인터>
 * 두개의 포인터가 1에서 시작한다. 둘다 1, 1을 가리킨다.
 * 그 사이 값들을 다 더한 후 목표값과 비교한다.
 * 모자라면 뒤 포인터가 한칸 전진 (큰수를 더함)
 * 넘치면 앞 포인터가 한칸 전진 (작은 수를 뺌)
 * 이런 방식으로 빠짐없이 셀 수 있을 것 같다.
 */
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        int head = 1;
        int tail = 1;
        int sum = 1;
        int cnt = 0;

        while (head <= n && tail <= n) {
            if (sum == n) {
                cnt++;
                sum -= head;
                head++;
            }
            else if (sum > n) {
                sum -= head;
                head++;
            }
            else {
                tail++;
                sum += tail;
            }
        }

        System.out.println(cnt);
    }
}

// java Main.java < input.txt > output.txt
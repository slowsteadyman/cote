import java.io.*;
import java.util.*;

/**
 * <좋은 수>
 * 수의 위치가 다르면 같은 수도 다른 수이다.
 * 수는 최대 2000개, 각 수는 10억 이하
 * 어떤 수가 입력수에 포함돼있는지 저장하는 맵을 만든다.
 * 2000C2로 수를 뽑아서 맵을 확인하고 있으면 되는거다.
 */
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[] nums = new int[n];
        HashMap<Integer, Integer> numsCount = new HashMap<>();

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(st.nextToken());
            nums[i] = num;
            numsCount.merge(num, 1, Integer::sum);
        }

        int answer = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int target = nums[i] + nums[j];
                int cnt = numsCount.getOrDefault(target, 0);

                if (nums[i] == 0 && nums[j] == 0) {
                    if (cnt == 2) cnt = 0;
                } else if (nums[i] == 0 || nums[j] == 0) {
                    if (cnt == 1) cnt = 0;
                }

                answer += cnt;
                numsCount.merge(target, -cnt, Integer::sum);
            }
        }

        System.out.println(answer);
    }
}

// java Main.java < input.txt > output.txt/
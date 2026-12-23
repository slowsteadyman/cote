import java.io.*;
import java.util.*;

/**
 * <DNA 비밀번호>
 * 모든 부분 문자열을 순회하면서 알파벳 개수를 센다.
 * 최소조건을 만족하면 비밀번호로 쓸 수 있다.
 * 첫번째 부분문자열로 acgt 개수를 초기화한다.
 * 검증 -> 다음 부분문자열로 갈때 맨 앞 알파벳은 -1, 새로 들어오는 알파벳은 +1을 한다.
 * 끝까지 루프 반복한다.
 */
public class Main {
    static String s;
    static int a = 0, c = 0, g = 0, t = 0;
    static int answer = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int pn = Integer.parseInt(st.nextToken());

        s = br.readLine();

        st = new StringTokenizer(br.readLine());
        int con1 = Integer.parseInt(st.nextToken());
        int con2 = Integer.parseInt(st.nextToken());
        int con3 = Integer.parseInt(st.nextToken());
        int con4 = Integer.parseInt(st.nextToken());

        for (int i = 0; i < pn; i++) {
            add(i);
        }
        if (a >= con1 && c >= con2 && g >= con3 && t >= con4) answer++;

        for (int i = 1; i + pn <= n; i++) {
            sub(i - 1);
            add(i + pn - 1);
            if (a >= con1 && c >= con2 && g >= con3 && t >= con4) answer++;
        }

        System.out.println(answer);
    }

    private static void add(int i) {
        char dna = s.charAt(i);
        switch (dna) {
            case 'A':
                a++;
                break;
            case 'C':
                c++;
                break;
            case 'G':
                g++;
                break;
            case 'T':
                t++;
                break;
        }
    }

    private static void sub(int i) {
        char dna = s.charAt(i);
        switch (dna) {
            case 'A':
                a--;
                break;
            case 'C':
                c--;
                break;
            case 'G':
                g--;
                break;
            case 'T':
                t--;
                break;
        }
    }
}

// java Main.java < input.txt > output.txt/
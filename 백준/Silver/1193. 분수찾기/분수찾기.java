import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n = Integer.parseInt(br.readLine());
		int d = 1;
		
		// 몇 번째 줄인지 확인 (d)
		// (n)
		while (n > d) {
			n -= d;
			d++;
		}

		int a = 0, b = 0;
//		System.out.println(d + " " + n);
		
		// (d)가 짝수이거나 홀수일 경우
		if (d % 2 == 0) {
			a = n;
			b = d - n + 1;
		} else {
			a = d - n + 1;
			b = n;
		}
		
		System.out.printf("%d/%d", a, b);
	}
}

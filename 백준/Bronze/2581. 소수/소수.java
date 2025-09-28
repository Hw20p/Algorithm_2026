import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int m = Integer.parseInt(br.readLine());
		int n = Integer.parseInt(br.readLine());
		
		int sum = 0, min = 0;
		boolean f = true;
		for (int i = m; i <= n; i++) {
			if (i == 1) continue;
			
			boolean f2 = true;
			for (int j = 2; j < i; j++) {
				if (i % j == 0) {
					f2 = false;
				}
			}
			
			if (f2) {
				sum += i;
				if (f) {
					min = i;
					f = false;
				}
			}
		}
		
		if (sum == 0 || min == 0) {
			System.out.println(-1);
		} else {
			System.out.println(sum);
			System.out.println(min);
		}
	}
}

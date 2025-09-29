import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String[] a = br.readLine().split(" ");
		int n = Integer.parseInt(a[0]);
		int m = Integer.parseInt(a[1]);
		
		char[][] arr = new char[n][m];
		for (int i = 0; i < n; i++) {
			String s = br.readLine();
			for (int j = 0; j < m; j++) {
				arr[i][j] = s.charAt(j);
			}
		}
		
		int x = 0, y = 0, min = 100000000;
		while (true) {
			int cntW = 0; // W로 시작하는 보드
			int cntB = 0; // B로 시작하는 보드
			
			for (int i = x; i < 8 + x; i++) {
				for (int j = y; j < 8 + y; j++) {
					
					// 시작이 W거나 B인 경우를 모두 구함. 
					if (((i - x) + (j - y)) % 2 == 0) {
						if (arr[i][j] != 'W') cntW++;
						if (arr[i][j] != 'B') cntB++;
					} else {
						if (arr[i][j] != 'B') cntW++;
						if (arr[i][j] != 'W') cntB++;
					}
				}
			}

			int num = Math.min(cntW, cntB);
			if (min > num) {
				min = num;
			}
			
			y++;
			if (y > m - 8) {
				y = 0;
				x++;
			}
			if (x > n - 8) {
				break;
			}
		}
		
		System.out.println(min);
	}
}

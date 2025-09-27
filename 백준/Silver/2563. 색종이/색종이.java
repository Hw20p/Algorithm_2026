import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int[][] arr = new int[101][101];
		int n = Integer.parseInt(br.readLine());
		
		for (int i = 0; i < n; i++) {
			String[] input = br.readLine().split(" ");
			int x = Integer.parseInt(input[0]);
			int y = Integer.parseInt(input[1]);
			
			for (int ii = x; ii < x + 10; ii++) {
				for (int jj = y; jj < y + 10; jj++) {
					arr[ii][jj]++;
				}
			}
		}
		
		int cnt = 0;
		for (int i = 1; i < 101; i++) {
			for (int j = 1; j < 101; j++) {
				if (arr[i][j] != 0) {
					cnt++;
				}
			}
		}
		System.out.println(cnt);
	}
}

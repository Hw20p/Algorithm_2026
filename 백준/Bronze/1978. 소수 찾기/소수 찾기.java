import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n = Integer.parseInt(br.readLine());
		int[] arr = new int[n];
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		for (int i = 0; i < n; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		
		int count = 0;
		for (int i : arr) {
			boolean f = true;
			
			for (int j = 2; j < i; j++) {
				if (i % j == 0) {
					f = false;
				}
			}
			
			if (f && i != 1) {
				count++;
			}
		}
		System.out.println(count);
	}
}

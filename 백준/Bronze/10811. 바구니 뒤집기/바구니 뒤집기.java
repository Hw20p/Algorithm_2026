import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		StringTokenizer st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());
		
		int[] arr = new int[n + 1];
		for (int i = 0; i <= n; i++) {
			arr[i] = i;
		}
		
		for (int i = 0; i < m; i++) {
			st = new StringTokenizer(br.readLine());
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());
			
			int t = b;
			for (int j = a; j <= b; j++) {
				if (t <= j) break;
				else {
					int temp = arr[j];
					arr[j] = arr[t];
					arr[t] = temp;
					t--;
				}
			}
		}

		for (int i = 1; i <= n; i++) {
			System.out.print(arr[i] + " ");
		}
	}
}

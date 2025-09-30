import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n = Integer.parseInt(br.readLine());
		String[][] arr = new String[n][2];
		
		for (int i = 0; i < n; i++) {
			String[] input = br.readLine().split(" ");
			
			arr[i][0] = input[0];
			arr[i][1] = input[1];
		}
		
		Arrays.sort(arr, new Comparator<String[]>() {
			public int compare(String[] a, String[] b) {
				return Integer.parseInt(a[0]) - Integer.parseInt(b[0]);
			}
		});
		
		for (String[] s : arr) {
			for (String ss : s) {
				System.out.print(ss + " ");
			}
			System.out.println();
		}
	}
}

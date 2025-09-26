import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int[] arr = new int[26];
		Arrays.fill(arr, -1);
		String s = br.readLine();
		
		int idx = 0;
		for (char i : s.toCharArray()) {
			int num = (int) i - 97;
			if (arr[num] == -1) {
				arr[num] = idx++;
			} else {
				idx++;
			}
		}
		
		for (int i : arr) {
			System.out.print(i + " ");
		}
	}
}

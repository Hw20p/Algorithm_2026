import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n = Integer.parseInt(br.readLine());
		
		HashSet<String> set = new HashSet<String>();
		
		for (int i = 0; i < n; i++) {
			set.add(br.readLine());
		}
		
		String[] arr = new String[set.size()];
		int idx = 0;
		for (String s : set) {
			arr[idx++] = s;
		}
		
		Arrays.sort(arr, (a, b) -> {
			if (a.length() != b.length()) {
				return Integer.compare(a.length(), b.length());
			} else {
				return a.compareTo(b);
			}
		});
		
		for (String s : arr) {
			System.out.println(s);
		}
	}
}

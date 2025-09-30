import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		String[] input = br.readLine().split(" ");
		int n = Integer.parseInt(input[0]);
		int m = Integer.parseInt(input[1]);
		
		Set<String> set = new HashSet<String>();
		for (int i = 0; i < n; i++) {
			set.add(br.readLine());
		}
		
		int cnt = 0;
		for (int i = 0; i < m; i++) {
			String s = br.readLine();
			if (set.contains(s)) cnt++;
		}
		System.out.println(cnt);
	}
}


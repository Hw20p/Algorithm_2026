import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		String[] input = br.readLine().split(" ");
		int n = Integer.parseInt(input[0]);
		int m = Integer.parseInt(input[1]);
		
		HashMap<String, String> map = new HashMap<>();
		HashMap<String, String> map2 = new HashMap<>();
		
		for (int i = 1; i <= n; i++) {
			String s = br.readLine();
			map.put(s, String.valueOf(i));
			map2.put(String.valueOf(i), s);
		}
		
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < m; i++) {
			String s = br.readLine();
			
			if (map.containsKey(s)) {
				sb.append(map.get(s)).append('\n');
			} else {
				sb.append(map2.get(s)).append('\n');
			}
		}
		System.out.println(sb);
	}
}


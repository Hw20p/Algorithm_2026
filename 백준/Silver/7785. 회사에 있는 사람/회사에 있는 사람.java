import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n = Integer.parseInt(br.readLine());
		HashSet<String> set = new HashSet<>();
		
		for (int i = 0; i < n; i++) {
			String[] input = br.readLine().split(" ");
			
			if (input[1].equals("enter")) {
				set.add(input[0]);
			} else {
				set.remove(input[0]);
			}
		}
		
		ArrayList<String> list = new ArrayList<>(set);
		Collections.sort(list, Collections.reverseOrder());
		
		StringBuilder sb = new StringBuilder();
		for (String s : list) {
			sb.append(s).append('\n');
		}
		System.out.println(sb);
	}
}


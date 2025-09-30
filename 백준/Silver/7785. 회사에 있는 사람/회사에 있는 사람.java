import java.io.*;
import java.util.*;
import java.util.Map.Entry;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n = Integer.parseInt(br.readLine());
		
		HashMap<String, String> map = new HashMap<>();
		
		for (int i = 0; i < n; i++) {
			String[] input = br.readLine().split(" ");
			if (map.containsKey(input[0])) {
				map.remove(input[0]);
			} else if (input[1].equals("enter")) {
				map.put(input[0], input[1]);
			}
		}
		
		ArrayList<String> list = new ArrayList<>(map.keySet());
		Collections.sort(list, Collections.reverseOrder());
		
		for (String i : list) {
			System.out.println(i);
		}
	}
}


import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		
		int idx = 0;
		int n = Integer.parseInt(br.readLine());
		int[] arr = new int[n];
		int[] arr2 = new int[n];
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		for (int i = 0; i < n; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
			arr2[i] = arr[i];
		}
		
		Arrays.sort(arr2);
		
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		for (int i : arr2) {
			if (!map.containsKey(i)) {
				map.put(i, idx++);
			}
		}
		
		for (int i : arr) {
			sb.append(map.get(i)).append(" ");
		}
		System.out.println(sb);
	}
}


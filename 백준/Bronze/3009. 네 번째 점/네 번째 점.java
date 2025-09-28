import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		Map<Integer, Integer> mapx = new TreeMap<Integer, Integer>();
		Map<Integer, Integer> mapy = new HashMap<Integer, Integer>();
		
		for (int i = 0; i < 3; i++) {
			String[] input = br.readLine().split(" ");
			int x = Integer.parseInt(input[0]);
			int y = Integer.parseInt(input[1]);
			
			mapx.put(x, mapx.getOrDefault(x, 0) + 1);
			mapy.put(y, mapy.getOrDefault(y, 0) + 1);
		}

		for (Map.Entry<Integer, Integer> e : mapx.entrySet()) {
			if (e.getValue() == 1) {
				System.out.print(e.getKey() + " ");
			}
		}
		
		for (Map.Entry<Integer, Integer> e : mapy.entrySet()) {
			if (e.getValue() == 1) {
				System.out.print(e.getKey() + " ");
			}
		}
		
	}
}

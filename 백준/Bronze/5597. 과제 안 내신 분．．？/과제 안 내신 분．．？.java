import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int[] arr = new int[31];
		
		for (int i = 0; i < 28; i++) {
			int n = Integer.parseInt(br.readLine());
			arr[n]++;
		}
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		for (int i = 1; i <= 30; i++) {
			if (arr[i] == 0) 
				list.add(i);
		}
		
		Collections.sort(list);
		for (int i : list) {
			System.out.println(i);
		}
	}
}
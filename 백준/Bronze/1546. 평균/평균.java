import java.io.*;
import java.util.*;
import java.util.stream.Stream;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n = Integer.parseInt(br.readLine());
		int[] arr = Stream.of(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		int max = 0;
		
		for (int i : arr) {
			if (max < i) { 
				max = i;
			}
		}
		
		double num = 0.0;
		for (int i : arr) {
			num += (double)i / max * 100;
		}
		System.out.println(num / n);
	}
}

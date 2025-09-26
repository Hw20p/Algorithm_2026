import java.io.*;
import java.util.*;
import java.util.stream.Stream;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n = Integer.parseInt(br.readLine());
		int min = 1_000_001, max = -1_000_001;
		int[] arr = Stream.of(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		
		for (int i : arr) {
			if (i > max) max = i;
			if (i < min) min = i;
		}
		System.out.println(min + " " + max);
	}
}
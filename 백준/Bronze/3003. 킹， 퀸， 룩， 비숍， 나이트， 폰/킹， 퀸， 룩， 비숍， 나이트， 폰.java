import java.io.*;
import java.util.*;
import java.util.stream.Stream;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int[] arr1 = {1, 1, 2, 2, 2, 8};
		int[] arr2 = Stream.of(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		
		for (int i = 0; i < arr1.length; i++) {
			int a = arr1[i], b = arr2[i];
			System.out.print(a - b + " ");
		}
	}
}

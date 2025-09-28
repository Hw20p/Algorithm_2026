import java.io.*;
import java.util.*;
import java.util.stream.Stream;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		while (true) {
			int[] arr = Stream.of(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
			int a = arr[0];
			int b = arr[1];
			int c = arr[2];
			
			if (a == 0 && b == 0 && c == 0) {
				break;
			}
			
			Arrays.sort(arr);
			if (arr[0] + arr[1] <= arr[2]) {
				System.out.println("Invalid");
				continue;
			}
			
			if (a == b && b == c) System.out.println("Equilateral");
			else if (a == b || b == c || c == a) System.out.println("Isosceles");
			else System.out.println("Scalene");
		}
	}
}

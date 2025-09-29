import java.io.*;
import java.util.*;
import java.util.stream.Stream;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int[] arr = Stream.of(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		Arrays.sort(arr);
		
		while (true) {
			if (arr[0] + arr[1] > arr[2]) {
				break;
			} else {
				arr[2]--;
			}
		}
		
		System.out.println(arr[0] + arr[1] + arr[2]);
	}
}

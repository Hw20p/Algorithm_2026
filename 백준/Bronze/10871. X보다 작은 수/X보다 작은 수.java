import java.io.*;
import java.util.*;
import java.util.stream.Stream;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String[] input = br.readLine().split(" ");
		int N = Integer.parseInt(input[0]);
		int X = Integer.parseInt(input[1]);
		int[] A = Stream.of(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		
		for (int i : A) {
			if (i < X) 
				System.out.print(i + " ");
		}
	}
}
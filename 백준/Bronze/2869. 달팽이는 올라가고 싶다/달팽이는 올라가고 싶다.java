import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		String[] input = br.readLine().split(" ");
		int A = Integer.parseInt(input[0]);
		int B = Integer.parseInt(input[1]);
		int V = Integer.parseInt(input[2]);
		
		V -= A;
		
		int answer = V / (A - B) + 1;
		if (V % (A - B) != 0) {
			answer++;
		}
		
		System.out.println(answer);
	}
}

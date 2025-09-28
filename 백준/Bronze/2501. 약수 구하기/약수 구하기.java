import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String[] input = br.readLine().split(" ");
		int a = Integer.parseInt(input[0]);
		int b = Integer.parseInt(input[1]);
		
		int idx = 0;
		for (int i = 1; i <= a; i++) {
			if (a % i == 0) {
				idx++;
			}
			
			if (idx == b) {
				System.out.println(i);
				return;
			}
		}
		System.out.println(0);
	}
}

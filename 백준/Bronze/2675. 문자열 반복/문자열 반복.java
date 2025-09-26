import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n = Integer.parseInt(br.readLine());
		
		for (int i = 0; i < n; i++) {
			String[] input = br.readLine().split(" ");
			int r = Integer.parseInt(input[0]);
			String s = input[1];
			
			for (char ch : s.toCharArray()) {
				String ss = String.valueOf(ch);
				System.out.print(ss.repeat(r));
			}
			System.out.println();
		}
	}
}

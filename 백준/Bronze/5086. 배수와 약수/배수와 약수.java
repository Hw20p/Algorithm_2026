import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		while (true) {
			String[] input = br.readLine().split(" ");
			int a = Integer.parseInt(input[0]);
			int b = Integer.parseInt(input[1]);
			
			if (a == 0 && b == 0) {
				break;
			}
			
			if (Math.max(a, b) % Math.min(a, b) == 0) {
				if (a > b) {
					System.out.println("multiple");
				} else {
					System.out.println("factor");
				}
			} else {
				System.out.println("neither");
			}
		}
	}
}

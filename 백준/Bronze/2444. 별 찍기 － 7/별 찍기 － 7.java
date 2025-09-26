import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n = Integer.parseInt(br.readLine());
		
		for (int i = 1; i <= n; i++) {
			System.out.print(" ".repeat(n - i));
			System.out.println("*".repeat(2 * i - 1));
		}
		
		for (int i = n - 1; i > 0; i--) {
			System.out.print(" ".repeat(n - i));
			System.out.println("*".repeat(2 * i - 1));
		}
	}
}

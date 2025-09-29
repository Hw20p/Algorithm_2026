import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n = Integer.parseInt(br.readLine());
		
		int min = 10000;
		for (int i = 0; i < 5000; i++) {
			for (int j = 0; j < 5000; j++) {
				if (i * 5 + j * 3 == n) {
					min = Math.min(min, i + j);
				}
			}
		}
		System.out.println(min == 10000 ? -1 : min);
	}
}

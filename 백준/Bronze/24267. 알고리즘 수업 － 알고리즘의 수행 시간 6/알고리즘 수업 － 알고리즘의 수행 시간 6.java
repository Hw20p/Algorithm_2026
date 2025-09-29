import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		long n = Long.parseLong(br.readLine());
		long sum = 0;
		long total = 0;
		
		int j = 1;
		for (int i = 0; i < n - 2; i++) {
			sum += j;
			total += sum;
			j++;
		}
		
		System.out.println(total);
		System.out.println(3);
	}
}

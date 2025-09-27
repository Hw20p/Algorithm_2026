import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n = Integer.parseInt(br.readLine());
		
		for (int i = 0; i < n; i++) {
			int num = Integer.parseInt(br.readLine());
			
			int a = num / 25;
			num %= 25;
			
			int b = num / 10;
			num %= 10;
			
			int c = num / 5;
			int d = num %= 5;
			
			System.out.printf("%d %d %d %d\n", a, b, c, d);
		}
	}
}

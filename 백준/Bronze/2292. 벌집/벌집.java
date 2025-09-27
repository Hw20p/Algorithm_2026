import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n = Integer.parseInt(br.readLine());
		int num = 2;
		int i = 1;
		
		if (n == 1) {
			System.out.println(1);
			return;
		}
		
		while (true) {
			if (num > n) {
				break;
			}
			
			num = num + 6 * i;
			i++;
		}
		
		System.out.println(i);
		
		// 2 -> 8 -> 20 -> 38
	}
}

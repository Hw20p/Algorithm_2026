import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n = Integer.parseInt(br.readLine());
		int answer = 0;
		
		for (int i = n; i > 0; i--) {
			int sum = 0;
			String num = String.valueOf(i);
			
			sum += i;
			for (char ch : num.toCharArray()) {
				sum += ch -'0';
			}
			
			if (sum == n) {
				answer = i;
			}
		}
		System.out.println(answer);
	}
}

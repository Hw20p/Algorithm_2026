import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int a = Integer.parseInt(br.readLine());
		String b = br.readLine();
		String b2 = "";
		
		for (int i = b.length() - 1; i >= 0; i--) {
			b2 += b.charAt(i);
		}
		
		for (char i : b2.toCharArray()) {
			int num = i - '0';
			System.out.println(a * num);
		}
		System.out.println(a * Integer.parseInt(b));
	}
}
import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String n = br.readLine();
		String num = br.readLine();
		int total = 0; 
		
		for (char i : num.toCharArray()) {
			total += i - '0';
		}
		System.out.println(total);
	}
}

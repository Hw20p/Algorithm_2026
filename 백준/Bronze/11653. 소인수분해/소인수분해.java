import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int num = Integer.parseInt(br.readLine());
		
		int i = 2;
		while (num >= i) {
			if (num % i == 0) {
				System.out.println(i);
				num /= i;
			} else {
				i++;
			}
		}
	}
}

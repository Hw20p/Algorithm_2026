import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n = Integer.parseInt(br.readLine());
		
		int num = 0, cnt = 0;
		while (cnt < n) {
			String s = String.valueOf(num);
			if (s.contains("666")) cnt++;
			num++;
		}
		System.out.println(num - 1);
	}
}

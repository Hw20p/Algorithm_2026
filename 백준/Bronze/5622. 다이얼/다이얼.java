import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String[] arr = {"ABC", "DEF", "GHI", "JKL", "MNO", "PQRS", "TUV", "WXYZ"};
		String s = br.readLine();
		int sum = 0;

		for (char ch : s.toCharArray()) {
			String str = String.valueOf(ch);
			
			for (int i = 0; i < arr.length; i++) {
				if (arr[i].contains(str)) {
					sum += i + 3;
				}
			}
		}
		System.out.println(sum);
	}
}

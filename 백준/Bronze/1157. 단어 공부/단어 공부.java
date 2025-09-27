import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int[] arr = new int[27];
		String s = br.readLine().toUpperCase();
		
		for (char ch : s.toCharArray()) {
			int num = ch - 65;
			arr[num]++;
		}
		
		int max = 0, idx = 0;
		for (int i = 0; i < arr.length; i++) {
			if (max < arr[i]) {
				max = arr[i];
				idx = i;
			}
		}
		
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			if (max == arr[i]) 
				count++;
		}
		
		if (count > 1) {
			System.out.println("?");
		} else {
			System.out.println((char) (idx + 65));
		}
	}
}

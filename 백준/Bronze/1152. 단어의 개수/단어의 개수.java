import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String str = br.readLine().trim();
		String[] arr = str.split(" ");
		int count = 0;
		
		for (String i : arr) {
			if (!i.isBlank()) 
				count++;
		}
		
		System.out.println(count);
	}
}

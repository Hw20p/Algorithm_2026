import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n = Integer.parseInt(br.readLine());
		String[] nums = br.readLine().split(" ");
		int v = Integer.parseInt(br.readLine());
		int count = 0;
		
		for (String i : nums) {
			int num = Integer.parseInt(i);
			if (num == v) count++; 
		}
		System.out.println(count);
	}
}
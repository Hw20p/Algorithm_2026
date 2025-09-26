import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String[] nums = br.readLine().split(" ");
		
		StringBuilder sb = new StringBuilder(nums[0]);
		int a = Integer.parseInt(sb.reverse().toString());
		
		sb = new StringBuilder(nums[1]);
		int b = Integer.parseInt(sb.reverse().toString());
		
		System.out.println(Math.max(a, b));
	}
}

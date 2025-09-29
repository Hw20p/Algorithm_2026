import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String[] input = br.readLine().split(" ");
		int a1 = Integer.parseInt(input[0]);
		int a0 = Integer.parseInt(input[1]);
		
		int c = Integer.parseInt(br.readLine());
		int n0 = Integer.parseInt(br.readLine());
		
		if (a1 * n0 + a0 <= c * n0 && c >= a1) System.out.println(1);
		else System.out.println(0);
	}
}

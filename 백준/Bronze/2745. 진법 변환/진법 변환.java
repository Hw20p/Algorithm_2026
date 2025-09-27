import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		String[] input = br.readLine().split(" ");
		String n = input[0];
		
		int b = Integer.parseInt(input[1]);
		int answer = Integer.parseInt(n, b);
		
		System.out.println(answer);
	}
}

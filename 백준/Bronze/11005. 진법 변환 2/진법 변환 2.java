import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		String[] input = br.readLine().split(" ");
	
		int n = Integer.parseInt(input[0]);
		int b = Integer.parseInt(input[1]);
		String answer = Integer.toString(n, b).toUpperCase();
		
		System.out.println(answer);
	}
}

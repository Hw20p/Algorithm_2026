import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String[] input = br.readLine().split(" ");
		int A = Integer.parseInt(input[0]) * 60;
		int B = Integer.parseInt(input[1]);
		int C = Integer.parseInt(br.readLine());
		
		int answer = A + B + C;
		
		if (answer / 60 > 23) {
			System.out.println(answer / 60 % 24 + " " + answer % 60);
		} else {
			System.out.println(answer / 60 + " " + answer % 60);
		}
	}
}
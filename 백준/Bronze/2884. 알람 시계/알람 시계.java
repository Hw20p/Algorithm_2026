import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String[] input = br.readLine().split(" ");
		int h = Integer.parseInt(input[0]) * 60;
		int m = Integer.parseInt(input[1]);
		
		int answer = h + m - 45;
		
		if (answer < 0) {
			System.out.println(23 + " " + (60 - Math.abs(answer) % 60));
		} else if (answer == 0) {
			System.out.println(0 + " " + 0);
		} else {
			System.out.println(answer / 60 + " " + answer % 60);
		}
	}
}
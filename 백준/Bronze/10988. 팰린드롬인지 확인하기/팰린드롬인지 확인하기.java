import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		StringBuilder sb = new StringBuilder(br.readLine());
		String a = sb.toString();
		String b = sb.reverse().toString();
		
		System.out.println(a.equals(b) ? 1 : 0);
	}
}

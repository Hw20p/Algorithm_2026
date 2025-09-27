import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String[] arr = {"c=", "c-", "dz=", "d-", "lj", "nj", "s=", "z="};
		
		String s = br.readLine();
		
		for (String i : arr) {
			s = s.replaceAll(i, "0");
		}
		
		System.out.println(s.length());
	}
}

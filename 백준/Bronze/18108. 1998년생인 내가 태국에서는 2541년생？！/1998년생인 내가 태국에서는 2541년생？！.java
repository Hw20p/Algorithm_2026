import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int num = 2541 - 1998;
		int y = Integer.parseInt(br.readLine()) - num;
		
		System.out.println(y);
	}
}
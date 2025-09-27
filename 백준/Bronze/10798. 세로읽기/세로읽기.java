import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		Character[][] arr = new Character[5][15];
		for (int i = 0; i < 5; i++) {
			Arrays.fill(arr[i], '=');
			
			String s = br.readLine();
			for (int j = 0; j < s.length(); j++) {
				arr[i][j] = s.charAt(j);
			}
		}
		
		for (int j = 0; j < 15; j++) {
			for (int i = 0; i < 5; i++) {
				if (arr[i][j] != '=') 
					System.out.print(arr[i][j]);
			}
		}
	}
}

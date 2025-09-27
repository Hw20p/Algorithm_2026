import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n = Integer.parseInt(br.readLine());
		int cnt = 0;
		for (int i = 0; i < n; i++) {
			String s = br.readLine();
			
			boolean flag2 = true;
			
			for (int j = 0; j < s.length(); j++) {
				boolean flag = false;
				for (int k = j + 1; k < s.length(); k++) {
					if (s.charAt(j) == s.charAt(k) && flag) {
						flag2 = false;
					} else if (s.charAt(j) != s.charAt(k)){
						flag = true;
					}
				}
				if (flag2 == false) break;
			}
			if (flag2) cnt++;
		}
		System.out.println(cnt);
	}
}

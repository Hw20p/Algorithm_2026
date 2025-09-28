import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n = Integer.parseInt(br.readLine());
		int[] xx = new int[n];
		int[] yy = new int[n];
		
		for (int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			
			xx[i] = Integer.parseInt(st.nextToken());
			yy[i] = Integer.parseInt(st.nextToken());
		}
		
		Arrays.sort(xx);
		Arrays.sort(yy);
		
		System.out.println((xx[n - 1] - xx[0]) * (yy[n - 1] - yy[0]));
	}
}

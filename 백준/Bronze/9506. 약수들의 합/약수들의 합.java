import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		while (true) {
			int num = Integer.parseInt(br.readLine());
			
			if (num == -1) break;
			
			List<Integer> list = new LinkedList<Integer>();
			int sum = 0;
			for (int i = 1; i < num; i++) {
				if (num % i == 0) {
					sum += i;
					list.add(i);
				}
			}

			if (sum == num) {
				System.out.print(num + " = ");
				for (int j = 0; j < list.size(); j++) {
					if (j == list.size() - 1) {
						System.out.println(list.get(j));
					} else {
						System.out.print(list.get(j) + " + ");
					}
				}
			} else {
				System.out.println(num + " is NOT perfect.");
			}
		}
	}
}

import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		Map<String, Double> map = new LinkedHashMap<>();
		
		double a = 4.5;
		String[] b = {"A+", "A0", "B+", "B0", "C+", "C0", "D+", "D0", "F"};
		for (int i = 0; i < 9; i++) {
			if (b[i].equals("F")) 
				a -= 0.5;
			
			map.put(b[i], a);
			a -= 0.5;
		}
		
		double sum = 0.0, cnt = 0.0;
		for (int i = 0; i < 20; i++) {
			String[] s = br.readLine().split(" ");
			
			double num = Double.parseDouble(s[1]);
			String grade = s[2];
			
			if (grade.equals("P")) {
				continue;
			}
			
			double t = num * map.get(grade);
			cnt += num;
			sum += t;
		}
		
		System.out.printf("%6f", sum / cnt);
	}
}

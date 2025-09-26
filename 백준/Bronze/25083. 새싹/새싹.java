import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String[] s = {
				"         ,r'\"7",
				"r`-_   ,'  ,/",
				" \\. \". L_r'",
				"   `~\\/",
				"      |",
				"      |"
		};
		
		for (String i : s) 
			System.out.println(i);
	}
}

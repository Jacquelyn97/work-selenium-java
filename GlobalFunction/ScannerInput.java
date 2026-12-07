package GlobalFunction;

import java.util.Scanner;

public class ScannerInput {
	
	private static Scanner input = new Scanner(System.in);

	public static char AlphabetInput(String res1) {
		System.out.print(res1);
		return input.next().toUpperCase().charAt(0);
	}
	
	public static int NumberInput(String res2) {
		System.out.print(res2);
		return input.nextInt();
	}
}

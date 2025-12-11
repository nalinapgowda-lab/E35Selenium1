package hardCoding;

import java.util.Random;

public class GeneratingRandomAlphabets {

	public static void main(String[] args) {
		Random rand = new Random();
		if(rand.nextBoolean()) {
			System.out.println((char)('a' + rand.nextInt(26)));
		}else {
			System.out.println((char)('A' + rand.nextInt(26)));
		}

	}

}

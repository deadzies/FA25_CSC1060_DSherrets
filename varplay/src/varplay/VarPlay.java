package varplay;

public class VarPlay {

	public static void main(String[] args) {
		int a;
		int b;
		a = 1;
		b = a+1;
		//32 bits
		int c = a + b;
		float f = 1.1f;
		double d = 2.2;
		System.out.println(f*10);
		System.out.println(f+f+f+f+f+f+f+f+f+f);
		char ch = 'a';
		String word = "toooo";
		String word2 = "much";
		System.out.println(word + " " + word2);
		boolean bool = true;
		System.out.println("" + bool + !bool);
		if(bool) System.out.println("We're Good");
		System.out.println(word + " has " + word.length() + " letters");
	}

}

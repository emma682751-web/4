package h2;

public class H2_main {
	public static void main(String args[]) {
		int input = 10;
		boolean x, y, a, b, c;
		x = (input == 10 || input == 11);
		y = (input == 11 || input == 1);
		a = (x && y);
		b = (x || x != y);
		c = (!y);
		
		System.out.println(x);
		System.out.println(y);
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
	}
}

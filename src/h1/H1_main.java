package h1;

public class H1_main {
	public static void main(String args[]) {
		int zone = 5;
		double price = 0;
		
		price = 2;
		
		switch(zone) {
		case 5:
			price += 0.7;
		case 4:
		case 3:
			price += 0.5;
		case 2:
			price += 0.35;
		case 1:
			break;
		default:
			price = 4;
			break;		
		}
		System.out.println(price);
	}
}

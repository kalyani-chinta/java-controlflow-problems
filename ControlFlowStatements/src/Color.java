import java.util.Scanner;
public class Color {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		char ch=sc.next().charAt(0);
		switch(ch) {
		case 'r':
			System.out.println("red");
			break;
		case 'b':
			System.out.println("blue");
			break;
		case 'y':
			System.out.println("yellow");
			break;
		case 'o':
			System.out.println("orange");
			break;
		default:
			System.out.println("Invalid");
	}

}
}

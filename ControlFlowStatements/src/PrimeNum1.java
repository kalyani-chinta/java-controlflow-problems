import java.util.Scanner;
public class PrimeNum1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		for(int n=10;n<=99;n++) {
			int cnt=0;
			for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				cnt++;
			}
			}if(cnt==0) {
				System.out.print(n+" ");
			}
		}
	}
}

import java.util.Scanner;
public class Prime {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int x=0;
		int cnt=0;
		while(n>0) {
			int temp=n%10;
			for(int i=1;i<=temp;i++) {
				if(temp%i==0) {
					cnt++;
				}
				if(cnt==2)
					System.out.println(Math.max(x,temp));
			}
			n/=10;
		}
	}

}
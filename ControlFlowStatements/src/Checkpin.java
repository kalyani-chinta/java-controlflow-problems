public class Checkpin {
	public static void main(String[] args) {
		int n1=7852,n2=1087;
		int x=0,y=9;
		while(n1>0) {
			int d=n1%10;
			x=Math.max(x,d);
			n1/=10;
		}
		while(n2>0) {
			int d=n2%10;
			y=Math.min(y,d);
			n2/=10;
		}
		System.out.print(x+y);
	}
}
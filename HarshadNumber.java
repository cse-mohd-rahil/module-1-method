import java.util.Scanner;
class HarshadNumber{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter n: ");
		int n=sc.nextInt();
		int t=n;
		int sum=0;
		while(t!=0){
			int digit=t%10;
			sum+=digit;
			t/=10;
		}
		if(n%sum==0){
			System.out.println(n+" is a Harshad number!");
		}
		else{
			System.out.println(n+" is not a Harshad number!");
		}
	}
}
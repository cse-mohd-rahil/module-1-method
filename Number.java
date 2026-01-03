import java.util.Scanner;
class Number{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter n: ");
		int n=sc.nextInt();
		if(n>0){
			int sum=0;
			for(int i=1;i<n;i++){
				if(n%i==0){
					sum+=i;
				}
			}
			if(sum<0){
				System.out.println(n+" is a Deficient number!");
			}
			else if(sum>0){
				System.out.println(n+" is an Abundant number!");
			}
			else{
				System.out.println(n+"is a Perfect number!");
			}
		}
		else{
			System.out.println("Invalid Number!");
		}
	}
}
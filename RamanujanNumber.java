class RamanujanNumber{
	public static void func(int n){
		int sum=0;
		int t=n;
		while(n!=0){
			sum+=n%10;
			n/=10;
		}
		int rev=0;
		int s=sum;
		while(s!=0){
			rev=(rev*10)+s%10;
			s/=10;
		}
		if(sum*rev==t){
			System.out.println(t+" is a Ramanujan Number");
		}
		else{
			System.out.println(t+" is not a Ramanujan number");
		}
	}
}
class DisariumNumber{
	public static void func(int n){
		int sum=0;
		int count=0;
		int t=n;
		while(n!=0){
			count++;
			n/=10;
		}
		int temp=t;
		while(t!=0){
			sum+=Math.pow(t%10,count--);
			t/=10;
		}
		if(sum==temp){
			System.out.println(temp+" is a Disarium Number");
		}
		else{
			System.out.println(temp+" is not a Disarium number");
		}
	}
}
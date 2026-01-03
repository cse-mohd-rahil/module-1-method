class Palindrome{
	public static void func(int n){
		int rev=0;
		int rem=0;
		for(int t=n;t!=0;t/=10){
			rem=t%10;
			rev=(rev*10)+rem;
		}
		if(n==rev){
			System.out.println(n+" is a palindrome number!");
		}
		else{
			System.out.println(n+" is not a palindrome number!");
		}
	}
}
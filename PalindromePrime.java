class PalindromePrime{
	public static void func(int n){
		int rev=0;
		int rem=0;
		boolean isPrime=true;
		for(int t=n;t!=0;t/=10){
			rem=t%10;
			rev=(rev*10)+rem;
		}
		if(n==rev){
			for(int i=2;i<n;i++){
				if(n%i==0){
					isPrime=false;
					break;
				}
			}
			if(isPrime){
				System.out.println(n + " is a prime palindrome number!");
			}
			else{
				System.out.println(n+" is a composite palindrome number");
			}
		}
		else{
			System.out.println(n+" is not a palindrome number!");
		}
	}
}
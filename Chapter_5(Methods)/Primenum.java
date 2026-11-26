//given number check prime number or not


import java.util.Scanner;


class Primenum{

	private static boolean isPrime(int n){

		if(n==1)
		return false;

	for(int i=2; i<=n/2; i++)
	{
	if(n%i==0)
	return false;
	}
	return true;
		
  	}
	public static void main(String[] args){

		Scanner sc = new Scanner(System.in);
	System.out.print("Please enter the number: ");
	int num = sc.nextInt();
	if(isPrime(num))
	System.out.print("The number is prime ");
	else
	System.out.print("The number is not a prime ");
}
}

		


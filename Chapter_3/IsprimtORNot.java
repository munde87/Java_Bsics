/*given number check whether number is prime or not */


import java.util.Scanner;
	
	class IsprimtORNot
{
	public static void main(String[] args)
{
	Scanner sc = new Scanner(System.in);

	System.out.print("Enter any number: ");
	int num = sc.nextInt();

	boolean isprime = true;

	for(int i = 2; i <= num/2; i++)
{
	if(num%i == 0)
{
	isprime = false;	
	break;
}
}
	if(isprime)
	System.out.print("Number is prime number");

	else
	System.out.print("Number is not a prime number");

}
}

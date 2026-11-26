/*give number find summetion 
 num = 12345
 summetion = 1+2+3+4+5*/


import java.util.Scanner;

class Summetion
{
	public static void main(String[] args)
{	
	Scanner sc = new Scanner(System.in);

	System.out.print("PLEASE ENTER ANY DIGITS: ");
	int num = sc.nextInt();
	
	int sum = 0;
	
	while(num>0)
{
	int rem = num%10;
	num = num/10;
	sum = sum+rem;
}
	System.out.print("THE SUMMESTION OF ALL DIGITS IS: " +sum);

}
}
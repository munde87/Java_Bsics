/* Given any decimal number convert it into binary
(25) = (11001)*/


import java.util.Scanner;
class DecToBin
{
	 public static void main(String[] args)
{
	Scanner sc = new Scanner(System.in);
	
	System.out.print("PLEASE ENTER THE ANY DECIMAL NUMBER: ");
	int dec = sc.nextInt();

	int bin = 0 , p = 1;

	while(dec>0)
{
	int rem = dec%2;
	dec = dec/2;
	bin = bin+rem*p;
	p = p*10;
}
	System.out.print("The binary of: " +dec+ " is: " +bin);
}
}
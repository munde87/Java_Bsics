/* Given any binary number convert it into decimal
(11001) = (25)*/


import java.util.Scanner;

class BinToDec
{
	public static void main(String[] args)
{
	Scanner sc = new Scanner(System.in);
	
	System.out.print("PLEASE ENTER THE ANY BINARY NUMBER: ");
	int bin = sc.nextInt();
	
	int dec = 0, p = 1;
	
	while(bin>0)
{
	int rem = bin%10;
	bin = bin/10;
	dec = dec+rem*p;
	p = p*2;
}

	System.out.print("BINARY IS : " +dec);

}
}
	
	
	
	
	

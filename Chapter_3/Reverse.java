/*give number find reverse  
 num = 12345
 rev = 54321*/



/*import java.util.Scanner;

class Reverse
{
	public static void main(String[] args)
{	
	Scanner sc = new Scanner(System.in);

	System.out.print("PLEASE ENTER ANY DIGITS: ");
	int num = sc.nextInt();
	
	int rev = 0;
	
	while(num>0)
{
	int rem = num%10;
	num = num/10;
	rev = rem+rev*10;
}
	System.out.print("THE REVERSE OF ALL DIGITS IS: " +rev);

}
}*/



import java.util.Scanner;

class Reverse
{
	public static void main(String[] args)
{	
	Scanner sc = new Scanner(System.in);

	System.out.print("PLEASE ENTER ANY DIGITS: ");
	int num = sc.nextInt();
	
	int c = 0;
	int temp = num;
	while(num>0)
	{
	c++;
	temp = temp/10;
}

 	int rev = 0;
	while(num>0)
{
	int rem = num%10;
	num = num/10;
	rev = rev + rem*(int) Math.pow(10, c-1);
	c--;
}
System.out.print("THE REVERSE OF ALL DIGITS IS: " + rev);

}
}
	
	
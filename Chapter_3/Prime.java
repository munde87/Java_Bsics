/* find all prime numbers from 1 to 100*/


class Prime
{
	public static void main(String[] args)
{

	System.out.println("ALL PRIME NUMBERS FROM 1 TO 100");

	int count = 0;
	for(int num = 2; num<= 100; num++)
{
	int i = 0;
	for(i= 2; i < num; i++)
{
	if(num%i == 0)
	break;
}

	if(i == num)
{
	System.out.println(" " +num);
	count++;
}
}
	System.out.print("The count is: " +count);

}
}


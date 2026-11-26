/*find all element which are divisible by 4 & 6 between 1 to 100*/

class DivisibleNumber
{
	public static void main(String[] args)


{
	int count = 0;
	System.out.println("The numbers which are divisiable by 4 & 6 are");
	
	for(int i = 1; i <= 100; i++)
{
	if((i%4==0) && (i%6==0))
{
	count++;
	System.out.println(" " +i);
	
}
}
System.out.print("Total count is: " +count);
}
}
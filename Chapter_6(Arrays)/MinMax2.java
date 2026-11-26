//given an array find out min & max element

import java.util.Scanner;

class MinMax2
{
   private static int Maxelement(int[] A)
	{
		int max = A[0];
		for(int i=1;i<A.length;i++)
		{
			if(max<A[i])
			max=A[i];
		}
		return max;
	}


   private static int Minelement(int[] A)
	{
		int min = A[0];
		for(int i=1;i<A.length;i++)
		{
			if(min>A[i])
			min=A[i];
		}
		return min;
	}
  
   public static void main(String[] args)
{
	Scanner sc = new Scanner(System.in);
	int[] A = new int[20];

	for(int i=0; i<A.length; i++)
	{
		System.out.print("Enter element of A [" +i+ "]:");
		A[i] = sc.nextInt();
	}
	
	System.out.print("Array elements are [");
	for(int i=0; i<A.length; i++)
	{ 
	if(i<A.length-1)
	System.out.print(A[i]+",");
	else
	System.out.println(A[i]+"]");
	}




	int a = Maxelement(A);
	System.out.println("The Max element from array is: " +a);

	a = Minelement(A);
	System.out.print("The Min element from array is: " +a);
}
}
//Arrya Declaration 

import java.util.Scanner;

class ArrayDeclaration 
{
  public static void main(String args[])
{
    	Scanner sc = new Scanner(System.in);
	int[] A = new int[10];

	for(int i=0; i<A.length; i++)
	{
		System.out.print("Enter element oa A [" +i+ "]:");
		A[i] = sc.nextInt();
	}
	
	System.out.print("Array elements are [");
	for(int i=0; i<A.length; i++)
	{ 
	if(i<A.length-1)
	System.out.print(A[i]+",");
	else
	System.out.print(A[i]+"]");
	}
}
}

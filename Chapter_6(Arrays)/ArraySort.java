/* given an array sort the array
 let A[] = {3,5,2,56,8,9,2,4,5,7,7,9,7,64,4,4};*/

import java.util.Arrays;


class ArraySort
{
   private static void sort(int[] A)
{
	for(int i=0; i<A.length-1;i++)
	{
	for(int j=i+1;j<A.length;j++)
	{
		if(A[i]>A[j])
		{
			int temp=A[i];
			     A[i]=A[j];
			    A[j]=temp;
		}
		   
	}
        }
	
}
   public static void main(String args[])
{
	int A[] = {3,5,2,56,8,9,2,4,5,7,7,9,7,64,4,4};

	System.out.println("Array before sort is: " +Arrays.toString(A));
	sort(A);
	System.out.print("Array after sort is: " +Arrays.toString(A));
}
}
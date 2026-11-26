/* Given an array delete an element at given position 
	A=[5,0,2,9,8,7,6,4,1] pos=beg
			      pos=last
			      pos=ann  */

import java.util.Arrays;


class Deletion
{
   private static int[] deletion(int[] A, int pos)
{
	int[] B = new int[A.length-1];
	for(int i=0; i<B.length;i++)
	{
		if(i<pos-1)
		   B[i]=A[i];
		else if(i==pos-1)
		    continue;
		else
		    B[i-1]=A[i];
	}
	return B;
}
   public static void main(String args[])
{
	int A[] = {5,0,2,9,8,7,6,4,1};
	int pos=5;
	System.out.println("Array before deletion is: " +Arrays.toString(A));
	int[] B = deletion(A,pos);
	System.out.print("Array after deletion is: " +Arrays.toString(B));
}
}
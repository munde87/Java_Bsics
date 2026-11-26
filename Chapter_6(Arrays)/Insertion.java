/* Given an array insert an element at given position 
	A=[5,0,2,9,8,7,6,4,1] pos=beg
			      pos=last
			      pos=ann  */

import java.util.Arrays;


class Insertion
{
   private static int[] insertion(int[] A, int ele, int pos)
{
	int[] B = new int[A.length+1];
	for(int i=0; i<B.length;i++)
	{
		if(i<pos-1)
		   B[i]=A[i];
		else if(i==pos-1)
		    B[i]=ele;
		else
		    B[i]=A[i-1];
	}
	return B;
}
   public static void main(String args[])
{
	int A[] = {5,0,2,9,8,7,6,4,1};
	int ele=25, pos=5;
	System.out.println("Array before insertion is: " +Arrays.toString(A));
	int[] B = insertion(A,ele,pos);
	System.out.print("Array after insertion is: " +Arrays.toString(B));
}
}
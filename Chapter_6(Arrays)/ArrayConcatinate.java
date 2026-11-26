/* Given 2 arrays concatenate into third array
eg: let A = [2,4,6,9]
    let B = [1,2,7,3,10]
    let C = [2,4,6,9,1,2,7,3,10] */


import java.util.Arrays;


class ArrayConcatinate
{
   private static int[] concatenate(int[] A, int[] B)
{
	int[] C = new int[A.length+B.length];
	int index=0;
	for(int i=0; i<C.length;i++)
	{
		if(i<A.length)
		   C[i]=A[i];
                 else
		   C[i]=B[index++];
	}
return C;
}
   public static void main(String args[])
{
	int A[] = {2,4,6,9};
	int B[] = {1,2,7,3,10};
	System.out.println("Array before concatenate is: " +Arrays.toString(A));
	System.out.println("Array before concatenate is: " +Arrays.toString(B));
	int[] C = concatenate(A,B);
	System.out.print("Array after modification is: " +Arrays.toString(C));

}
}
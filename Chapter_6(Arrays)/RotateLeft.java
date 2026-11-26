/*given an array rotate left by i position
	let A = [1,2,3,4,5]
	output = [2,3,4,5,1]*/


import java.util.Arrays;

class RotateLeft
{
  private static void rotateleft(int[] A)
{
	int ele = A[0];
	
		
	for(int i=0;i<A.length;i++)
	{
		if(i<A.length-1)
		A[i]=A[i+1];
  		else
		A[i]=ele;
	}
}

   public static void main(String[] args)
{
	int A[] = {1,2,3,4,5};
	
	System.out.println("Array before rotate: " +Arrays.toString(A));
	
	rotateleft(A);
	System.out.print("Array before rotate: " +Arrays.toString(A));

	

}
}
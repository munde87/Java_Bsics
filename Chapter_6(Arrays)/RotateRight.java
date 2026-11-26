/*given an array rotate right by 1 position
	let A = [1,2,3,4,5]
	output = [5,1,2,3,4]*/


import java.util.Arrays;

class RotateRight
{
  private static void rotateright(int[] A)
{
	int ele = A[4];
	
		
	for(int i=A.length-1;i>=0;i--)
	{
		if(i==0)
			A[i]=ele;
		else
			A[i]=A[i-1];
  				
	}
}

   public static void main(String[] args)
{
	int A[] = {1,2,3,4,5};
	
	System.out.println("Array before rotate: " +Arrays.toString(A));
	
	rotateright(A);
	System.out.print("Array before rotate: " +Arrays.toString(A));

	

}
}
import java.util.Arrays;

class ArraySort{
	
	private static void sort(int[] A)
{

	for(int i=0; i<A.length-1; i++)
	{
		for(int j=i+1; j<A.length; j++)
		{	if(A[i]>A[j])
			{
			      int temp=A[i];
				 A[i]=A[j];
				A[j]=temp;
			}
		}
	}
}

public static void main(String[] args)
{
	int A[]={55, 44, 22, 11, 33};
	System.out.println("Array bedore sort is: " +Arrays.toString(A));

	sort(A);
	System.out.print("Array After sort is: " +Arrays.toString(A));
}
}


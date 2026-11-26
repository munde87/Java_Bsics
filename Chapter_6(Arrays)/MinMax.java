/*given an array find out min & max element
	let A = [80,110,60,40,120,115,20,200,230,100,50]*/


class MinMax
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
	int A[] = {80,110,60,40,120,115,20,200,230,100,50};
	int a = Maxelement(A);
	System.out.println("The Max element from array is: " +a);

	a = Minelement(A);
	System.out.print("The Min element from array is: " +a);
}
}
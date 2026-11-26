/*given an array find out first and second largest number 
	let A = [80,110,60,40,120,115,20,200,230,100,50]*/


class FirstSecondLargest
{
   
 private static void FirstSecondLargest(int[] A)
{
	int large1 = A[0];
	int large2 = A[1];

	if(large1<large2)
	{
	    int temp = large2;
		large2 = large1;
		large1 = temp;
	}
	for(int i=2; i<A.length; i++)
	{
		if(large1<A[i])
		{
			large2 = large1;
			large1 = A[i];
		}
		else if(large2<A[i])
			large2 = A[i];
	}
	System.out.print("First largest is: " +large1+ " and Second largest is: " +large2);
}

   public static void main(String[] args)
{
	int A[] = {80,110,60,40,120,115,20,200,230,100,50};

	FirstSecondLargest(A);

}
}
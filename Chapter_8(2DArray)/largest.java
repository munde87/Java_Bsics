/* Given 2D array find out largest element
	[3 8 7 2]  row = 8
	[4 2 9 1]  row = 9
	[6 3 2 2]  row = 6
	[3 5 2 7]  row = 7
*/


class largest {
  private static void largestArray(int[][] A)
  {
	for(int i=0; i<4; i++)
	{
		int max = 0;
		for(int j=0; j<4; j++)
		{
			if(max<A[i][j])
			{
				max = A[i][j];
			}
		}
	System.out.println("largest elemnent from each row is: " +max);

	}
 }
	
  public static void main(String[] args)
  {
		int[][] A = {{3,8,7,2},{4,2,9,1},{6,3,2,2},{3,5,2,7}};
		largestArray(A);
  }
}	

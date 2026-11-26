/* Given 2D array find out summation of both daigonals
	[3 8 7 2]  
	[4 2 9 1]  
	[6 3 2 2]  
	[3 5 2 7]  
*/


class DiagonalAdd {
  private static int diagonalAdd(int[][] A)
  {
	int sum = A[0][0];
	for(int i=0; i<4; i++)
	{
		for(int j=0; j<4; j++)
		{
			if(i == j)
			{
				sum = sum + A[i][j];
			}
		}

	}
	System.out.println("principal diagonal addition: " +sum);
	return sum;
 }

    private static int diagonalsecAdd(int[][] A)
  {
	int sum = A[0][0];
	for(int i=0; i<4; i++)
	{
		for(int j=0; j<4; j++)
		{
			if(i+j == A.length-1)
			{
				sum = sum + A[i][j];
			}
		}

	}
	System.out.println("principal  sec diagonal addition: " +sum);
	return sum;
 }
	
  public static void main(String[] args)
  {
		int[][] A = {{3,8,7,2},{4,2,9,1},{6,3,2,2},{3,5,2,7}};
		diagonalAdd(A);
		diagonalsecAdd(A);
  }
}	

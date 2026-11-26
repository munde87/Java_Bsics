/* Given 2D array find out the upper  triangular matrix
	[3 8 7 2]  
	[4 2 9 1]  
	[6 3 2 2]  
	[3 5 2 7]  
*/
class UpperTriangulrMatrix {
  public static void main (String[] args)
  {
	int[][] A = {{3,8,7,2},{4,2,9,1},{6,3,2,2},{3,5,2,7}};
	System.out.println("Given matrix is \n");
		for(int i=0; i<4; i++)
		{
			for(int j=0; j<4; j++)
			{
				System.out.print(A[i][j]+" ");
			}
			System.out.println("\n");
		}
	
		for(int i=0; i<4; i++)
		{
			for(int j=0; j<4; j++)
			{
				if(i>j)
					A[i][j]=0;
			}
		}
		System.out.println("UpperTriangular matrix is \n");
		for(int i=0; i<4; i++)
		{
			for(int j=0; j<4; j++)
			{
				System.out.print(A[i][j]+" ");
			}
			System.out.println("\n");
		}
  }
}
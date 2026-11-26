//2DArray 


class TwoDArrayInit {
  public static void main(String[] args)
  {
	int[][] A = {{5,0,3},{-1,-2,3},{6,6,1},{7,8,2}};

	System.out.println("Length of array: " +A.length);
	System.out.println("A[2][1]: " +A[2][1]);
	System.out.println("2D Array is\n");
	for(int i=0; i<4; i++)
	{
		for(int j=0; j<3; j++)
		{
			System.out.print(A[i][j]+ " ");
		}
		System.out.println(" ");
 	}
}
}

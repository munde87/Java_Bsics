		//2DArray 


import java.util.Scanner;
class TwoDArrayInput {
  public static void main(String[] args)
  {
	Scanner sc = new Scanner(System.in);
	int[][] A = new int[4][3];
	for(int i=0; i<4; i++)
	{
		for(int j=0; j<3; j++)
		{
			System.out.println("Enyter the array element at: [" +i+ " " +j+ "]");
			A[i][j] = sc.nextInt();
		}
	}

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

/* shift all 0's at the end of array
 A = [2,4,0,1,9,0,0,4,3,8,0]
op = [2,4,1,9,4,3,8,0,0,0,0] */





import java.util.Arrays;

class ShiftzerotoEnd {
  private static void shift(int[] A)
  {
	int index = 0;
	for(int i=0; i<A.length; i++)
	{
		if(A[i]!=0)
			A[index++] = A[i];
	}
	for(int i=index; i<A.length; i++)
	{
		A[i]=0;
	}
	System.out.print("  "+Arrays.toString(A));
  }

  public static void main(String[] args)
  {
  	int[] A = {2,4,0,1,9,0,0,4,3,8,0};
	shift(A);
 }
}

	
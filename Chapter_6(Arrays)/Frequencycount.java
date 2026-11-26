/*Given array count frequency of each elements
  A = [5,0,2,5,3,4,2,9,1,2,2,5,4,0,1]
  op = 5 = 3  */


import java.util.Arrays;

class Frequencycount {
   private static void Frequencycount(int[] A)
   {
	boolean[] visited = new boolean[A.length];
	Arrays.fill(visited, false);
	for(int i=0;i<A.length;i++)
	{
		int count = 1;
		if(visited[i])
		continue;
		for(int j=i+1;j<A.length;j++)
		{
			if(A[i]==A[j])
			{
				count++;
				visited[j]=true; 
			}
		}
	    System.out.println("frequency of " +A[i]+ " is: " +count); 
	}
  
  }

  public static void main(String[] args)
  {
  	int[] A = {5,0,2,5,3,4,2,9,1,2,2,5,4,0,1};
	Frequencycount(A);
 }
}
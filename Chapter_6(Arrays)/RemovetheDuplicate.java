/*Given array count frequency of each elements remove repeated element
  A = [5,0,2,5,3,4,2,9,1,2,2,5,4,0,1]
	op = [5,0,2,3,4,9,1,]
*/
  

import java.util.Arrays;

class RemovetheDuplicate {
    private static void Duplicate(int [] A)
    {
	
	boolean[] visited = new boolean[A.length];
	Arrays.fill(visited, false);
	for(int i=0;i<A.length;i++)
	{
		if(visited[i])
		continue;
		for(int j=i+1;j<A.length;j++)
		{
			if(A[i]==A[j])
			{
				visited[j]=true; 
			}
	         }
         }
 	
	for(int i=0;i<A.length;i++)
	{
		if(visited[i])
		continue;
		else
		System.out.print(" " +A[i]);
	    
	}
  }

  public static void main(String[] args)
  {
  	int[] A = {5,0,2,5,3,4,2,9,1,2,2,5,4,0,1};
	Duplicate(A);
 }
}
  
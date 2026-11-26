/* given an array find subarray with zero sum 
A = [4,2,-3,1,6] */


class SubArray {
  private static void zerosum(int[] A) 
  {
	boolean isFound = false;
	
	for (int i = 0; i < A.length-1; i++) 
	{ 
		int sum = 0;
	for (int j = i; j < A.length; j++) 
	{
		sum = sum+A[j];
                if (sum == 0) {
		isFound = true;
		System.out.println("[" + i + ", " + j + "]");
			}
	}
	}
		
                if(!isFound)
	System.out.println("subarray not found");
  }

  public static void main(String[] args) 
  {
	int[] A = {4,2,-3,1,6};
        zerosum(A);
  }
}
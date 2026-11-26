/* given an array find subarray with given sum 
A = [2,4,1,3,5,2]  target = 9 */


class SubArray2 {
  private static void targetsum(int[] A, int target) 
  {
	boolean isFound = false;
	
	for (int i = 0; i < A.length-1; i++) 
	{ 
		int sum = 0;
	for (int j = i; j < A.length; j++) 
	{
		sum = sum+A[j];
                if (sum == target) {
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
	int[] A = {2,4,1,3,5,2};
        int target = 9;
        targetsum(A, target);
  }
}
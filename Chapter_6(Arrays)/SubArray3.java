/*A = [5,6,-5,5,3,5,3,-2,0]
target = 8
[-5,5,3,5], [3,5], [5,3]
find the maximum length subarray with given sum */


class SubArray3 {
  private static void targetsum(int[] A, int target) 
  {
	boolean isFound = false;
	int len = 0;

	
	for (int i = 0; i < A.length-1; i++) 
	{ 
		int sum = 0;
	for (int j = i; j < A.length; j++) 
	{
		sum = sum+A[j];
                if (sum == target) {
		isFound = true;
			if(len<j-i+1)
			{
				int beg=i;
				len = j-i+1;
				int end=j;
			}
		System.out.println("[" + i + ", " + j + "]");
			}
	}
	}
		
                if(!isFound)
	System.out.println("subarray not found");
  }
 


  public static void main(String[] args) 
  {
	int[] A = {5,6,-5,5,3,5,3,-2,0};
        int target = 8;
        targetsum(A, target);
  }
}
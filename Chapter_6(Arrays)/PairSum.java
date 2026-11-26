/* given array find the pairs of elements with given sum
   A = [2,3,4,6,8,2,1,4,6]
	target = 12
	op = (4,8) (6,6) (8,4)  */



class PairSum {
  private static void findPairs(int[] A, int target)
  {
	boolean isFound = false;
	int count = 0;
	for (int i = 0; i < A.length-1; i++) 
	{
	for (int j = i + 1; j < A.length; j++) 
	{
                if (A[i] + A[j] == target) {
		isFound = true;
		count++;
		System.out.println("(" + A[i] + ", " + A[j] + ")");
		}
		
                
        }
        }
	if(!isFound)
	System.out.println("Pair not found");

	System.out.println("Count is: " +count);

  }

  public static void main(String[] args) 
  {
	int[] A = {2, 3, 4, 6, 8, 2, 1, 4, 6};
        int target = 12;
        findPairs(A, target);
  }
}
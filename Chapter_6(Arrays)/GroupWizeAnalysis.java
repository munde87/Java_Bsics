/*given below is the list of marks obtained by a class of 50 students in an annual examination
		A = [43,65,51,27,79,11,56,61,82,09,25,36,07,49,555,63,74,81,49,37,40,49,16,75,87,91,33,24,58,78,65,56,76,67,45,54,36,63,12,21,73,49,51,19,39,49,68,93,85,59]*/


import java.util.Arrays;

class GroupWizeAnalysis {
  private static void groupanalysis (int[] A)
  {
	int[] freq = new int[11];
	Arrays.fill(freq,0);
	for(int i=0;i<A.length;i++)
	{
		++freq[A[i]/10];
	}
	System.out.println("Group wise Analysis");

	System.out.println("Sr.no    Group   Frequency");
	for(int i=0;i<freq.length;i++)
	{
		int low = i*10;
		int high;
	     		if(i==10)
				high = 100;
			else
				high = low  + 9;

	System.out.println("  "+(i+1)+ "     " +low+ "to" +high+ "     "+freq[i]);
	}
  }
 

  public static void main(String[] args)
  {
  	int[] A = {43,65,51,27,79,11,56,61,82,9,25,36,7,49,55,63,74,81,49,37,40,49,16,75,87,91,33,24,58,78,65,56,76,67,45,54,36,63,12,21,73,49,51,19,39,49,68,93,85,59};
	groupanalysis(A);
 }
}

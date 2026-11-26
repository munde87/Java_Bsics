/*Pattern problem
  5 5 5 5 5
  4 5 5 5 5
  3 4 5 5 5
  2 3 4 5 5
  1 2 3 4 5   print it*/


class Pattern14{
  public static void main(String[] args){
	System.out.println("||PATTERN PRINT||");

	for(int i=5; i>=1; i--)
	{
	  int k=i;

	for(int j=1; j<=5; j++)	
	{
		if(k<=5)
   		System.out.print(k+" ");
		else
   		System.out.print("5 ");
		k++;
	}
   		System.out.println(" ");
	}
}
}
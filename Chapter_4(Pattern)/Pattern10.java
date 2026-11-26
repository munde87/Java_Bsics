/* print pattern
5 4 3 2 1
5 4 3 2
5 4 3 
5 4 
5   print*/




class Pattern10{
  public static void main(String[] args){
 
	System.out.println("||PATTERN PRINT||");

	for(int i=1; i<=5; i++)
	{
		for(int j=5; j>=i; j--)
			System.out.print(j+" ");

	System.out.println(" ");
	}
      }
   }
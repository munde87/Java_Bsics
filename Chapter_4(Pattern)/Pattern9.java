/* print pattern
1 2 3 4 5
2 3 4 5
3 4 5
4 5
5   print*/




class Pattern9{
  public static void main(String[] args){
 
	System.out.println("||PATTERN PRINT||");

	for(int i=1; i<=5; i++)
	{
		for(int j=i; j<=5; j++)
			System.out.print(j+" ");

	System.out.println(" ");
	}
      }
   }
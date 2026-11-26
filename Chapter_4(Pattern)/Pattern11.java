/* print pattern
5 4 3 2 1
4 3 2 1
3 2 1
2 1
1 print*/




class Pattern11{
  public static void main(String[] args){
 
	System.out.println("||PATTERN PRINT||");

	for(int i=5; i>=1; i--)
	{
		for(int j=i; j>=1; j--)
			System.out.print(j+" ");

	System.out.println(" ");
	}
      }
   }
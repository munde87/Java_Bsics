/* print pattern
1 3 5 7 9 
3 5 7 9
5 7 9
7 9
9   print*/




class Pattern12{
  public static void main(String[] args){
 
	System.out.println("||PATTERN PRINT||");


	for(int i=1; i<=9; i=i+2)
	{
		for(int j=i; j<=9; j=j+2)
			System.out.print(j +" ");
		

	System.out.println(" ");
	}
      }
   }
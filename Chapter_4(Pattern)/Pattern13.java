/* print pattern
1
2 4
1 3 5
2 4 6 8
1 3 5 7 9 print*/




class Pattern13{
  public static void main(String[] args){
 
	System.out.println("||PATTERN PRINT||");

	for(int i=1; i<=5; i++)
	{
		int k=1;

		if(i%2==1)
		 k=1;
		else
		 k=2;
	
		for(int j=1; j<=i; j++){
			System.out.print(k+" ");
			k=k+2;
   }
	System.out.println(" ");
	}
      }
   }
   
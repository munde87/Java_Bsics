/*Pattern problem
  1 2 3 4 4 3 2 1
  1 2 3     3 2 1
  1 2         2 1
  1             1 print it*/


class Pattern19{
  public static void main(String[] args){
	System.out.println("||PATTERN PRINT||");
		
		int m=4;
	for(int i=1; i<=4; i++){

		for(int j=1; j<=4; j++)
		{
			if(j<=m)
			System.out.print(j);
			else
			System.out.print(" ");
		}
		
		for(int j=4; j>=1; j--)
		{
			if(j<=m)
			System.out.print(j);
			else
			System.out.print(" ");
		}
		m=m-1;
		System.out.println(" ");

			        }

}
}

			


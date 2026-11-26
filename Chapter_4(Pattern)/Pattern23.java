/*Pattern problem
        1  
      1 2 1
    1 2 3 2 1
  1 2 3 4 3 2 1
1 2 3 4 5 4 3 2 1
  1 2 3 4 3 2 1
    1 2 3 2 1
      1 2 1
        1
                   print it*/



class Pattern23{
  public static void main(String[] args){
	System.out.println("||PATTERN PRINT||");

	for(int i=1; i<=5; i++)
	{
		for(int sp=4; sp>=i; sp--)
			System.out.print(" ");
	
	for(int j=1; j<=i; j++)	
	{	
		System.out.print(j);
	}

	for(int j=i-1; j>=1; j--)	
	{
		System.out.print(j);
	}
	System.out.println(" ");
	}

	for(int i=4; i>=1; i--)
	{
		for(int sp=4; sp>=i; sp--)
			System.out.print(" ");
	
	for(int j=1; j<=i; j++)	
	{
		System.out.print(j);
	}

	for(int j=i-1; j>=1; j--)	
	{
		System.out.print(j);
	}
	System.out.println(" ");
	}

}
}
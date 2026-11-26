/*Pattern problem
      *    
     * *
    * * *
   * * * *
  * * * * *   print it*/


class Pattern15{
  public static void main(String[] args){
	System.out.println("||PATTERN PRINT||");
	
	for(int i=1; i<=5; i++){
		for(int sp=4; sp>=i; sp--)
			System.out.print(" ");

	for(int j=1; j<=i; j++)
			System.out.print("* ");

		System.out.println(" ");
	}
}
}

/*Pattern problem
       1
      2 3
     4 5 6
    7 8 9 10   print it*/


class Pattern18{
  public static void main(String[] args){
	System.out.println("||PATTERN PRINT||");
		int p=1;        

	for(int i=1; i<=4; i++){
		for(int sp=3; sp>=i; sp--)
			System.out.print(" ");
             
	for(int j=1; j<=i; j++)
			System.out.print(p++ +" ");

		System.out.println(" ");
	}
}
}

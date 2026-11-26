/*Pattern problem
   1 1 1 1 1
   1       1
   1       1
   1       1
   1 1 1 1 1   print it*/

		

class Pattern21{
  public static void main(String[] args){
	System.out.println("||PATTERN PRINT||");
	
   
   for(int i=1; i<=5; i++){
		for(int j=1; j<=5; j++){
	if((i==1||j==1) || (i==5||j==5))
		System.out.print("1 ");
	else
		System.out.print("  ");
}
	System.out.println(" ");
}
}
}
		
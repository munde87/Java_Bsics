//find even length words from given string

class EvenlengthString {
  public static void main(String[] args)
  {
	String s1 = "java is object oriented programming language used for coading";
	evenString(s1);
  }
   
private static void evenString(String s1)
{
	int count = 0;
	String[] str = s1.split("\\s");
	for(String Ss : str){
	   if(Ss.length() % 2 == 0)
	    {
		System.out.println(Ss+" ");
		count++;
	     }
			    }
		System.out.print("count is: " +count);

 }
}
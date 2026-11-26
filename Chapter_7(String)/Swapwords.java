//Given string swap the pair of words


class Swapwords {
  public static void main(String[] args)
  {
	String s1 = "java is object oriented programming language used for coading";
	swapWords(s1);
  }

  private static void swapWords(String s1)
{
	String[] str = s1.split("\\s");
	for(int i=0;i< str.length-1;i++)
	{
	 	String temp = str[i];
		str[i] = str[i+1];
		str[i+1] = temp;
	i++;
	}
	for(String Ss : str)
	System.out.print(Ss+" ");
	


  }
}
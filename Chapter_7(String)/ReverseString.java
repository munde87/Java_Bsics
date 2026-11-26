//given string print string of words in revrse order

class ReverseString {
  public static void main(String[] args)
  {
	String s1 = "java is object oriented programming language";
	reverse(s1);
  }
 
private static void reverse(String s1)
{
	String[] str = s1.split("\\s");
	for(int i=str.length-1;i>=0;i--)
	System.out.print(str[i]+" ");
 }
}
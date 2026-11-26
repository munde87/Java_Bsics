//given string is palindrome or not 


class Stringpalidrome {
  public static void main(String args[])
  {
	String str = "malayalam";
	if(isPalindrome(str))
	System.out.println("It is palindrome string");
	else
	System.out.print("It is not a palindrome string");
  }
	
  private static Boolean isPalindrome(String s)
  {
	char[] ch = s.toCharArray();
	for(int i=0; i<=ch.length/2; i++)
	{
		if(ch[i]!=ch[ch.length-1-i])
		return false;
	}
	return true;
  }
}

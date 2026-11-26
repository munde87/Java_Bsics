// given a two string find out both are panagram to each other





class PanagramicString {
  private static boolean isPanagram (String str)
  {
	if(str.length()<26)
	return false;

	str = str.toLowerCase();
	for(char ch='a';ch<='z';ch++)
	{
		boolean isfound = false;
		for(int i=0;i<str.length();i++)
		{
			if(ch == str.charAt(i))
			{
				isfound = true;
				break;
			}
		}
		if(!isfound)
		return false;
   	}
		return true;
 }

  public static void main(String[] args)
  {
	String str = "The quick brown fox jumps over the lazy dog";

	if(isPanagram(str))
		System.out.println("String is Panagram");
	else
		System.out.println("String is not Panagram");
  }
}
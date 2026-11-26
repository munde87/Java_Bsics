//given string count total no of vowels

class CountVowels {
 public static void main(String[] args)
 {
	String str = "nagpur";
	String s = Countvowels(str);
	
 }

  public static String Countvowels(String s)
  { 
			int count = 0;
			int count2 = 0;

			char[] ch = s.toCharArray();
			for(int i=0;i<ch.length;i++)
		{
			if(ch[i]=='a' || ch[i]=='e' || ch[i]=='i' || ch[i]=='o' || ch[i]=='u' || ch[i]=='A' || ch[i]=='E' || ch[i]=='I' || ch[i]=='O' || ch[i]=='U')
			{
				count++;
			}
			else
			{
				count2++;
			}
		}
		System.out.println("The no of vowels in given string is: "+count);
		System.out.print("The no of consonents in given string is: "+count2);

		String str = new String(ch);
		return str;
	
   }
}

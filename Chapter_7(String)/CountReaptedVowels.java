//given string count total no of vowels are reapted

class CountReaptedVowels {
 public static void main(String[] args)
 {
	String str = "aaarreeeooooiiuu";
	String s = Countreaptedvowels(str);
	
 }

  public static String Countreaptedvowels(String s)
  { 
			int count = 0;
			int countA = 0;
			int countE = 0;
			int countI= 0;
			int countO = 0;
			int countU = 0;
			int count2 = 0;

			char[] ch = s.toCharArray();
			for(int i=0;i<ch.length;i++)
		{
			if(ch[i]=='a' || ch[i]=='A')
			{
				countA++;
			}
			else if(ch[i]=='e' || ch[i]=='E')
			{
				countE++;
			}
			else if(ch[i]=='i' || ch[i]=='I')
			{
				countI++;
			}
			else if(ch[i]=='o' || ch[i]=='O')
			{
				countO++;
			}
			else if(ch[i]=='u' || ch[i]=='U')
			{
				countU++;
			}
			else
			{
				count2++;
			}
		}
	  	if (countA > 0)
            	System.out.println("a = " + countA);
        	if (countE > 0)
            	System.out.println("e = " + countE);
        	if (countI > 0)
            	System.out.println("i = " + countI);
        	if (countO > 0)
            	System.out.println("o = " + countO);
        	if (countU > 0)
		System.out.println("u = " + countU);
		else
		System.out.print("The no of consonents in given string is: "+count2);

		String str = new String(ch);
		return str;
	
   }
}

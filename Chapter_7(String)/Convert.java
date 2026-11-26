// Given string, convert tolowercase string to uppercase 

class Convert {
 public static void main(String[] args)
 {
	String str = "hsgroup";
	String s = Convertcase(str);
	System.out.print("String in uppercase: "+s);
 }

	public static String Convertcase(String s)
	{
		char[] ch = s.toCharArray();
		for(int i=0;i<ch.length;i++)
		{
			if(ch[i]>='a' && ch[i]<='z')
			{
				ch[i]=(char)(ch[i]-32);
			}
		}
		String str = new String(ch);
		return str;
	}
}
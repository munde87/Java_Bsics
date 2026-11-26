//given a string find the string after swapping each pair of character




class Swappair {
 public static void main(String[] args)
 {
	String str = "java is object oriented programming language";
	String s = swappair(str);
	
 }
  public static String swappair(String s)
  {
	char[] ch = s.toCharArray();
	for(int i=0;i<ch.length; i++)
	{
		if(ch[i]==' ')
			continue;
	else
	{
		if(ch[i+1]==' ')
			continue;
		else
		{
			char temp = ch[i];
			ch[i]=ch[i+1];
			ch[i+1]=temp;
			i++;
		}
	}
	}
	String s1 = new String(ch);
	System.out.print("String after swap is: " +s);
	return s1;
}
}
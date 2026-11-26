/*the string comparisison is based on Chinese dictonory chronological ordering of comparision where the difference between the Unicode character will decide if difference is greater than 0 then s1 greater than s2 otherwise negative then s1 is smaller than s2 if values are equal then strings are equal and ignore case.*/

/* Given 2 string compare both for largest 
	 string s1 = "nagpur";
	 string s2 = "pune";
	*/
class StringCompare {

 public static void main(String[] args)
 {
	String s1 = "nagpur";
	String s2 = "pune";
	if(compare(s1,s2)>0)
	System.out.print("String s1 is larger");
	else if(compare(s1,s2)<0)
	System.out.print("String s1 is smaller");
	else
	System.out.print("both String are same");
 }
  private static int compare(String s1, String s2)
  {
	char[] ch1 = s1.toCharArray(); 
	char[] ch2 = s2.toCharArray(); 
	int diff = 0;
	for(int i=0; i<ch1.length;i++)
	{
		if(ch1[i]>ch2[i])
		{
		diff = ch1[i]-ch2[i];
		break;
		}
	else
		if(ch1[i]<ch2[i])
		{
		diff = ch1[i]-ch2[i];
		break;
		}
	else 
	diff = 0;
	}
return diff;
}
}
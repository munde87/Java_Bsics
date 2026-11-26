


class StringComparison {
 public static void main(String[] args)
 {
	long start1 = System.currentTimeMillis();
		for(int i=1; i<=100000; i++)
		{
			String s1 = "hsgroup";
			String s2 = "nagpur";
		}
	long end1 = System.currentTimeMillis();
	System.out.println("Time taken to create string literal is: "+(end1-start1));

	long start2 = System.currentTimeMillis();
		for(int i=1; i<=100000; i++)
		{
			String s1 = new String("hsgroup");
			String s2 = new String("nagpur");
		}
	long end2 = System.currentTimeMillis();
	System.out.print("Time taken to create string object is: "+(end2-start2));
}
}


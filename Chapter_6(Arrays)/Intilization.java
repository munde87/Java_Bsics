//Array intilization


class Intilization
{

    public static void main(String[] args)
{
	int[] A = {-3,4,2,0,1,5,9,0};
	System.out.println("Array Length: "+A.length);
	System.out.println("Array element at pos 5: "+A[4]);
	System.out.print("Array elements are [");
	for(int i=0; i<A.length; i++)
{ 
	if(i<A.length-1)
	System.out.print(A[i]+",");
	else
	System.out.print(A[i]+"]");
}
}
}
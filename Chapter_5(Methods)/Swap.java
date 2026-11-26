//swap by method



class Swap{

	private static void swap(int a,int b){

	int temp = a;
	       a=b;
	       b=temp;
			}

public static void main(String[] args)
{
	int a = 20, b = 10;

System.out.print("The A: " +a+ " and B: " +b+ " before swap");

swap(a,b);
System.out.print("The A: " +a+ " and B: " +b+ " after swap");

}
}



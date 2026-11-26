/*FIND THE SUM OF THE SERIES

1. SUM = 1 + x + xpow2/2!+xpow3/3!..........xpown/n!. */


import java.util.Scanner;
class Sum2{
  public static void main(String[]args){

	Scanner sc = new Scanner(System.in);
	System.out.println("|| THIS IS THE SUM OF FOLLOWING SERIES ||");
	System.out.print("ENTER A VALID NO OF TERMS: ");
	int terms = sc.nextInt();
	System.out.print("ENTER A VALUE OF X: ");
	int x = sc.nextInt();

	double sum = 1;
	long fact = 1;

	for (int i = 1; i <= terms; i++)
	  {
		fact =fact * i;
		sum = sum + Math.pow(x, i)/fact;

	  }

	System.out.print("SUM OF SERIES IS: "+sum);

	}
    }
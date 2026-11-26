/*FIND THE SUM OF THE SERIES

1. SUM = 1/1!+1/2!..........1/n!. */


import java.util.Scanner;
class Sum{
  public static void main(String[]args){

	Scanner sc = new Scanner(System.in);
	System.out.println("|| THIS IS THE SUM OF FOLLOWING SERIES ||");
	System.out.print("ENTER A VALID NO OF TERMS: ");

	int terms = sc.nextInt();
	double sum = 0;
	long fact = 1;

	for (int i = 1; i <= terms; i++)
	  {
		fact =fact * i;
		sum = sum + 1.0/fact;

	  }

	System.out.print("SUM OF SERIES IS: "+sum);

	}
    }
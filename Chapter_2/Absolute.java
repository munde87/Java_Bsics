/*Find the absolute value of a number entered through the
keyboard. */


import java.util.Scanner;

class Absolute{

public static void main(String[] args){

Scanner sc = new Scanner(System.in);

System.out.print("Enter the value: ");
int n = sc.nextInt();

if(n<0)
System.out.print("The absolute value is: " +Math.abs(n));
else
System.out.print("The valse is already absolute");

}
}
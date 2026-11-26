/*Write a program to check whether a triangle is valid or not,
when the three angles of the triangle are entered through the
keyboard. A triangle is valid if the sum of all the three angles
is equal to 180 degrees. */


import java.util.Scanner;

class Triangle {

public static void main(String[] args){

Scanner sc = new Scanner(System.in);

System.out.print("Enter the first angle of triangle: ");
double t1 = sc.nextDouble();

System.out.print("Enter the second angle of triangle: ");
double t2 = sc.nextDouble();

System.out.print("Enter the third angle of triangle: ");
double t3 = sc.nextDouble();


if((t1+t2+t3) == 180)
System.out.print("The triangle is valid");
else
System.out.print("The triangle is Invalid");

}
}

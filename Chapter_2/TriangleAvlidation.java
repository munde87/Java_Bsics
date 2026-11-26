/*If the three sides of a triangle are entered through the
keyboard, write a program to check whether the triangle is
valid or not. The triangle is valid if the sum of two sides is
greater than the largest of the three sides. */


import java.util.Scanner;

class TriangleAvlidation{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);

System.out.print("Enter the first side of triangle: ");
double s1 = sc.nextDouble();

System.out.print("Enter the Second side of triangle: ");
double s2 = sc.nextDouble();


System.out.print("Enter the third side of triangle: ");
double s3 = sc.nextDouble();


if ((s1 + s2 > s3) && (s1 + s3 > s2) && (s2 + s3 > s1))
System.out.print("The triangle is valid");
else
System.out.print("The triangle is Invalid");
}
}
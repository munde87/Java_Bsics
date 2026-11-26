/*Given the length and breadth of a rectangle, write a program to
find whether the area of the rectangle is greater than its
perimeter. For example, the area of the rectangle with length = 5
and breadth = 4 is greater than its perimeter. */


import java.util.Scanner;

class AreaOfrect{

public static void main(String[] args){

Scanner sc = new Scanner(System.in);

System.out.print("Enter the length of rectangle: ");
double l = sc.nextDouble();

System.out.print("Enter the breadth of rectangle: ");
double b = sc.nextDouble();

double area = l*b;

double per = 2*(l+b);

if (area > per)
System.out.print("The area of the rectangle is: " + area + " with length = " + l + " and breadth = " + b + " is greater than its perimeter " +per);
else
System.out.print("The area of the rectangle is: " + area + " with length = " + l + " and breadth = " + b + " is less than its perimeter " +per);
}
}
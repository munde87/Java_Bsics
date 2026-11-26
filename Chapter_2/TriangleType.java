/* If the three sides of a triangle are entered through the
keyboard, write a program to check whether the triangle is
isosceles, equilateral, scalene or right angled triangle.*/

import java.util.Scanner;

class TriangleType{
public static void main(String[] args){

Scanner sc = new Scanner(System.in);

System.out.print("Plese enter the frist side of triangle: ");
double s1 = sc.nextDouble();

System.out.print("Plese enter the second side of triangle: ");
double s2 = sc.nextDouble();

System.out.print("Plese enter the third side of triangle: ");
double s3 = sc.nextDouble();

if(s1 == s2 && s2 == s3)
System.out.print("Triangle is Equilateral triangle");

else if(s1 == s2 || s2 == s3 || s1 == s3)
System.out.print("Triangle is Isoscale triangle");

else{
if(s1 == Math.sqrt(s2*s2 + s3*s3) || s2 == Math.sqrt(s1*s1 + s3*s3) || s3 == Math.sqrt(s1*s1 + s2*s2))
System.out.print("Triangle is scalen Right angle triangle");
else
System.out.print("Triangle is simple scalen triangle");
}
}
}
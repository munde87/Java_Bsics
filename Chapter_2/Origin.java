/*Given a point (x, y), write a program to find out if it lies on the
x-axis, y-axis or at the origin, viz. (0, 0). */


import java.util.Scanner;

class Origin{

public static void main(String [] args){

Scanner sc = new Scanner(System.in);

System.out.print("Enter the x co-ordinates: ");
int x = sc.nextInt();

System.out.print("Enter the y co-ordinates: ");
int y = sc.nextInt();

if(x == 0)
{
if(y == 0)
System.out.print("Co-ordinates lies in origin");
else
System.out.print("Co-ordinates lies on y-axis");
}
else
{
if(y == 0)
System.out.print("Co-ordinates lies on x-axis");
else
System.out.print("Co-ordinates lies on xy-plane");
}
}
}
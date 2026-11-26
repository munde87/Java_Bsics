/*If the ages of Ram, Shyam and Ajay are input through the
keyboard, write a program to determine the youngest of the
three. */

import java.util.Scanner;
class Youngest{
public static void main(String[] args){
           
              Scanner sc = new Scanner(System.in);
              System.out.print("Enter the age of ram: ");
              int r = sc.nextInt();
              System.out.print("Enter the age of shyam: ");
              int s = sc.nextInt();
              System.out.print("Enter the age of ajay: ");
              int a = sc.nextInt();

     if (r<s){
           
            if(r<a)
             System.out.print("Ram is youngest");
            else
             System.out.print("Ajay is youngest");

              }
     else{
           
            if(s<a)
             System.out.print("shyam is youngest");
             else
             System.out.print("Ajay is youngest");
        }
}
}
 



         
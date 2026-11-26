/*The policy followed by a company to process customer orders
is given by the following rules:
(a) If a customer order is less than or equal to that in stock
and has credit is OK, supply has requirement.
(b) If has credit is not OK do not supply. Send him
intimation.
(c) If has credit is Ok but the item in stock is less than has
order, supply what is in stock. Intimate to him data the
balance will be shipped. */

import java.util.Scanner;

class CustomerOrder{

public static void main(String[] args)
{
char ch = ' ';
Scanner sc = new Scanner(System.in);
do {
System.out.println("!! HS PVT LTD !!");

System.out.print("Please enter your credit (y for ok / n for not ok): ");
char cr = sc.next().charAt(0);
 int st = 20000;



if((cr == 'y'|| cr == 'Y'))
{
System.out.print("Please enter your order: ");
double or = sc.nextDouble();

   if(or <= st)
  System.out.print("Dear customer Your credits are ok and your order: " +or+ " Is dispatched");

  else 
System.out.print("Dear customer Your credits are ok and your order: " +or+ " Is dispatched and remaining order" +(or - st)+ " Will be delivered soon");

 
} 
else
System.out.print("Sorry! your credit are not ok");

}
while(ch == 'y' || ch == 'Y');
System.out.print("Thank you!");
}
}


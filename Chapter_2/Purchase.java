










import java.util.Scanner;

class Purchase
{
  
   public static void main(String[] args)
{
         char ch = ' ';
     Scanner sc = new Scanner(System.in);
   
do{
       System.out.print("Enter the purchase amount of Mill Cloth: ");
          double mc = sc.nextDouble();

       System.out.print("Enter the purchase amount of Handloom Cloth: ");
          double hc = sc.nextDouble();

      double amt = mc + hc;
   
   if(amt >=0 && amt <=100)
{
  double total = (mc+(hc-(0.05*100)));
System.out.println("The total amount to be paid: " +total);

}

   else if(amt >=101 && amt <=200)
{
double total = (mc-(0.05*100)+(hc-(0.075*100)));
System.out.println("The total amount to be paid: " +total);

}

   else if(amt >=201 && amt <=300)
{
 double total = (mc-(0.075*100)+(hc-(0.1*100)));
System.out.println("The total amount to be paid: " +total);

}

  else
{
 double total = (mc-(0.1*100)+(hc-(1.5*100)));
System.out.println("The total amount to be paid: " +total);

}
System.out.println("Do you want to continue for another customer (y\n)?");
ch = sc.next().charAt(0);
}
while(ch == 'y' || ch == 'Y');
System.out.print("Thank you!"); 
}
}
      
   
    


    
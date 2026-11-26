
/*Given three points (x1, y1), (x2, y2) and (x3, y3), write a
program to check if all the three points fall on one straight line. */




import java.util.Scanner;

 class Coordinates {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

System.out.print("Enter x1: ");
int x1 = input.nextInt();
System.out.print("Enter y1: ");
int y1 = input.nextInt();

       
        System.out.print("Enter x2: ");
        int x2 = input.nextInt();
        System.out.print("Enter y1: ");
        int y2 = input.nextInt();

      
        System.out.print("Enter x3: ");
        int x3 = input.nextInt();
        System.out.print("Enter y3: ");
        int y3 = input.nextInt();

        
     
        if ((y2 - y1) * (x3 - x2) == (y3 - y2) * (x2 - x1)) 
            System.out.println("Yes, they fall on a straight line.");
         else 
            System.out.println("No, they do not fall on a straight line.");
        

        
    }
}
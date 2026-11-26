




import java.util.Scanner;

class StudentResult {
public static void main(String[] args) {
   char ch = ' ';
Scanner sc = new Scanner(System.in);

do{


System.out.print("Enter the name of the student: ");
String name = sc.next();
sc.nextLine();

System.out.print("Enter marks of Subject 1 out of 100: ");
int s1 = sc.nextInt();

System.out.print("Enter marks of Subject 2 out of 100: ");
int s2 = sc.nextInt();

System.out.print("Enter marks of Subject 3 out of 100: ");
int s3 = sc.nextInt();

System.out.print("Enter marks of Subject 4 out of 100: ");
int s4 = sc.nextInt();

System.out.print("Enter marks of Subject 5 out of 100: ");
int s5 = sc.nextInt();

System.out.print("Enter marks of Subject 6 out of 100: ");
int s6 = sc.nextInt();

if((s1 > 0 && s1 <= 100) && (s2 > 0 && s2 <= 100) && (s3 > 0 && s3 <= 100) && (s4 > 0 && s4 <= 100) && (s5 > 0 && s5 <= 100) && (s6 > 0 && s6 <= 100))
{

double tot = s1 + s2 + s3 + s4 + s5 + s6;
double per = tot / 6.0;

System.out.println("The Student Name: " + name);
System.out.println("The Total Marks are: " + tot);
System.out.println("Total Percentage is: " + per + "%");

if (s1 >= 40 && s2 >= 40 && s3 >= 40 && s4 >= 40 && s5 >= 40 && s6 >= 40) 
{

if (per >= 90) 
System.out.println("The " + name + " has passed with Grade A+");

else if (per >= 80) 
System.out.println("The " + name + " has passed with Grade A");

else if (per >= 70) 
System.out.println("The " + name + " has passed with Grade B");

else if (per >= 60) 
System.out.println("The " + name + " has passed with Grade C");

else if (per >= 50) 
System.out.println("The " + name + " has passed with Grade D");

else 
System.out.println("The " + name + " has passed with Grade E");



}
 else {
System.out.println("The " + name + " has failed because he scored less than 40 marks in one or more subjects.");
System.out.println("Grade: F");

}
}

else {
System.out.println("Please check your enterd marks once again");
}
System.out.print("Do you want to continue for another student (y/n)?: ");
ch = sc.next().charAt(0);
}
while(ch == 'y' || ch == 'Y');
System.out.print("Thank you!"); 
       
}
}

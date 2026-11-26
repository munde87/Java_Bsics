/*A certain grade of steel is graded according to the following
conditions:
(i) Hardness must be greater than 50
(ii) Carbon content must be less than 0.7
(iii) Tensile strength must be greater than 5600
The grades are as follows:
Grade is 10 if all three conditions are met
Grade is 9 if conditions (i) and (ii) are met
Grade is 8 if conditions (ii) and (iii) are met
Grade is 7 if conditions (i) and (iii) are met
Grade is 6 if only one condition is met
Grade is 5 if none of the conditions are met
Write a program, which will require the user to give values of
hardness, carbon content and tensile strength of the steel
under consideration and output the grade of the steel. */

import java.util.Scanner;

class SteelGrade {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

System.out.print("Enter hardness: ");
int hardness = sc.nextInt();

System.out.print("Enter carbon content: ");
double carbon = sc.nextDouble();

System.out.print("Enter tensile strength: ");
int tensile = sc.nextInt();

if (hardness > 50 && carbon < 0.7 && tensile > 5600) 
System.out.println("Grade = 10");

else if (hardness > 50 && carbon < 0.7 && tensile < 5600) 
System.out.println("Grade = 9");

else if (carbon < 0.7 && tensile > 5600 && hardness < 50) 
System.out.println("Grade = 8");

else if (hardness > 50 && tensile > 5600 && carbon > 0.7) 
System.out.println("Grade = 7");

else if (hardness > 50 || carbon < 0.7 || tensile > 5600) 
System.out.println("Grade = 6");

else 
System.out.println("Grade = 5");
}
}


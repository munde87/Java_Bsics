/*A library charges a fine for every book returned late. For first
5 days the fine is 50 paise, for 6-10 days fine is one rupee and
above 10 days fine is 5 rupees. If you return the book after 30
days your membership will be cancelled. Write a program to
accept the number of days the member is late to return the
book and display the fine or the appropriate message. */

import java.util.Scanner;

class LibraryCharge{

public static void main(String[] args){

Scanner sc = new Scanner (System.in);

System.out.print("Please enter the late days to return the book: ");
int day = sc.nextInt();

double fine = 0;

if(day > 0 && day <= 5){
fine = 0.50 * day;
System.out.print("Total fine rs: " +fine+ " Late days: " +day);
}

else if(day > 5 && day <= 10){
fine = 2.5 * day;
System.out.print("Total fine rs: " +fine+ " Late days: " +day);
}
else if(day > 10 && day <= 30){
fine = 2.5 + 5 + (day-10) * 5.0;

System.out.print("Total fine rs: " +fine+ " Late days: " +day);
}
else {
System.out.print("memebership cancelled");
}


}
}
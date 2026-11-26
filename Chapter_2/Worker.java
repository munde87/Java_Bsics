/*In a company, worker efficiency is determined on the basis of
the time required for a worker to complete a particular job. If
the time taken by the worker is between 2 – 3 hours, then the
worker is said to be highly efficient. If the time required by
the worker is between 3 – 4 hours, then the worker is ordered
to improve speed. If the time taken is between 4 – 5 hours, the
worker is given training to improve his speed, and if the time
taken by the worker is more than 5 hours, then the worker has
to leave the company. If the time taken by the worker is input
through the keyboard, find the efficiency of the worker.*/

import java.util.Scanner;

class Worker{
public static void main(String[] args){

Scanner sc = new Scanner(System.in);

System.out.print("Please enter the hourse required to complete the task: ");
double hrs = sc.nextDouble();

if(hrs >= 2 && hrs <= 3)
System.out.print("The worker done the job in " +hrs + " hours then the worker is highly efficient");

else if(hrs >= 3 && hrs <= 4)
System.out.print("The worker done the job in " +hrs + " hours then the worker need to be improve speed");

else if(hrs >= 4 && hrs <= 5)
System.out.print("The worker done the job in " +hrs + " hours then the worker is given the training");

else if(hrs > 5)
System.out.print("The worker done the job in " +hrs + " hours then the worker is need to be leave");

else
System.out.print("the worker is best");
}
}
//given year check whether year is leap ot not



class LeapYear{

	private static boolean getYear(int y){
		
	if ((y%100==0&&y%400==0)||(y%10!=0&&y%4==0))
 	return true;
	else
	return false;
		}

	public static void main(String[] args){

	if(getYear(2023))
	System.out.print("This is a leap year");
	else
	System.out.print("This is not a leap year");
						
		}
}


	
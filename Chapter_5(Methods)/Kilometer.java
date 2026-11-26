//method in java for kilometer to all converter


class Kilometer
{
	private static double getMeter(double m)
	{
		double A = m*1000;
		return A;
	}

	private static double getCentimeter(double c)
	{
		double B = c*100;
		return B;
	}

	private static double getInch(double i)
	{
		double C = i/2.54;
		return C;
	}

	private static double getFoot(double b)
	{
		double D = b/12;
		return D;
	}
	public static void main(String[] args)
	{
		double A = getMeter(2);
			System.out.println("meter is: " +A);

			A = getCentimeter(2);
			System.out.println("centimeter is: " +A);

			 A = getInch(2);
			System.out.println("inch is: " +A);

			 A = getFoot(2);
			System.out.println("feet is: " +A);

	

	}
}

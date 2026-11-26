//method in java for Arithematic operations


class Arithmetic
{
	private static double getAddition(double c, double d)
	{
		double A = c+d;
		return A;
	}

		private static double getSubtraction(double c, double d)
	{
		double S = c-d;
		return S;
	}

	private static double getMul(double c, double d)
	{
		double M = c*d;
		return M;
	}

	private static double getDivision(double c, double d)
	{
		double D = c/d;
		return D;
	}

	private static double getModulus(double c, double d)
	{
		double O = c%d;
		return O;
	}


	public static void main(String[] args)
	{
		double A = getAddition(1,2);
			System.out.println("Addition is: " +A);

			A = getSubtraction(4,2);
			System.out.println("Subtraction is: " +A);

			 A = getMul(1,2);
			System.out.println("multiplication is: " +A);

			 A = getDivision(1,2);
			System.out.println("division is: " +A);

			 A = getModulus(1,2);
			System.out.println("reaminder is: " +A);



	}
}
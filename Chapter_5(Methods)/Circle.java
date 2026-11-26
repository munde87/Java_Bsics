//method in java for area and circumference


class Circle
{
	private static double getArea(double r)
	{
		double A = Math.PI*r*r;
		return A;
	}

	private static double getCircumference(double r)
	{
		double C =2*Math.PI*r;
		return C;
	}

	public static void main(String[] args)
	{
		double A = getArea(5.0);
			System.out.println("Area of circle is: " +A);

		double C = getCircumference(5.0);
			System.out.print("Circumference of circle is: " +C);
	}
}
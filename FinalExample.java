import java.util.Scanner;
class AreaPrg
{
	double  r;
	final float PI=3.14f;
	void getInput(double r)
	{
		this.r=r;
	}
	double circumference()
	{
		return(2*PI*r);	
	}
	
	double area()
	{
		return(PI*r*r);
	}
	
}
class FinalExample
{
	public static void main(String args[])
	{	double res=0;
		AreaPrg obj=new AreaPrg();
		Scanner sc=new Scanner(System.in);		
		System.out.println("Enter radius");
		double r=sc.nextDouble();
		obj.getInput(r);
		res=obj.circumference();
		System.out.println("Circumference of circle= "+res);
		res=obj.area();
		System.out.println("Area of Circle= "+res);

	}
}
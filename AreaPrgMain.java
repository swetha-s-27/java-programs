import java.util.Scanner;
class AreaPrg
{
	double len,brd, r;
	void getInput(double x, double y, double z)
	{
		len=x;
		brd=y;
        	r=z;
	}
	double sqArea()
	{
		return(len*len);	
	}
	double rectArea()
	{
		return(len*brd);
	}
	double cirArea()
	{
		return((22/7)*r*r);
	}
	
}
class AreaPrgMain
{
	public static void main(String args[])
	{
		AreaPrg obj=new AreaPrg();
		Scanner sc=new Scanner(System.in);		
		System.out.println("Enter Length of the square/rectagle");
		double a=sc.nextDouble();
		System.out.println("Enter breadth of square/rectangle");
		double b=sc.nextDouble();
		System.out.println("Enter radius of circle");
        	double c=sc.nextDouble();
		obj.getInput(a,b,c);
		double res=obj.sqArea();
		System.out.println("Area of Square= "+res);
		res=obj.rectArea();
		System.out.println("Area of Recatngle= "+res);
		res=obj.cirArea();
		System.out.println("Area of Circle= "+res);

	}
}
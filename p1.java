class p1
{
	public static void main(String args[])
	{
	//q1
		int a,b,temp;
		a=10;
		b=33;
		temp=0;
		System.out.println("Original numbers are: "+a+" and "+b);
		temp=a;
		a=b;
		b=temp;
		System.out.println("Swapped numbers are: "+a+" and "+b);
System.out.println("\n");
	//q2
		int n=10; int sum=0;
		for(int i=1;i<=10;i++)
			{
				sum=sum+i;
			}
		System.out.println("Total of first "+n+" natural numbers are: "+sum);
System.out.println("\n");
	//q3
		for(int i=1;i<=100;i++)
			{
				if(i%2!=0){
				System.out.println(i);}
			}
System.out.println("\n");
	//q5
		int x,y,z;
		x=25; y=3; z=12;
		if(x>y&&x>z){System.out.println(x+" is the largest of the three"); }
		else if(y>x&&y>z){System.out.println(y+" is the largest of the three"); }
		else {System.out.println(z+" is the largest of the three"); }
System.out.println("\n");
	//q6
		for(int i=1; i<=10; i++)
			{
				if((x%i==0) && (x/i==i)) {System.out.println(x+" is a perfect square");} 
			}
System.out.println("\n");
	//q7
		int num=-2;  
		if(num>0)  
		{  
			System.out.println("The number is positive.");  
		}  
 
		else if(num<0)  
		{  
			System.out.println("The number is negative.");  
		}  

		else  
		{  
			System.out.println("The number is zero.");  
		}  	
System.out.println("\n");
	//q8
		int n1=0;
		int n2=1;
		for (int i = 1; i <= n; ++i) {
      System.out.print(n1 + ", ");

      // compute the next term
      int n3 = n1 + n2;
      n1 = n2;
      n2=n3;}
System.out.println("\n");
	//q9
		int fact=1;      
  		for(int i=1;i<=n;i++){    
      			fact=fact*i;    
  				}    
  		System.out.println("Factorial of "+n+" is: "+fact);    

System.out.println("\n");
	//q10
 		int r,sum1=0;    
  		int num1=454; 
   		temp=num1;    
  		while(num1>0){    
  		 r=num1%10;   
   		sum1=(sum1*10)+r;    
  		 num1=num1/10;    
  		}    
  		if(temp==sum1)    
  		 System.out.println("palindrome number ");    
  		else    
   		System.out.println("not palindrome");  
System.out.println("\n");
	//q12	
		int number = 12345, reverse = 0;  
		while(number != 0)   
		{  
			int remainder = number % 10;  
			reverse = reverse * 10 + remainder;  
			number = number/10;  
		}  
		System.out.println("The reverse of the given number is: " + reverse);  	  

}
}
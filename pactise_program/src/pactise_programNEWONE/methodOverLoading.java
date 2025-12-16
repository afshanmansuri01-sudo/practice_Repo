package pactise_programNEWONE;

public class methodOverLoading 
{
	//int a=10; int b=20; double l =30.90; double m =50.50 ; double n=90.49;
	//int x=23; int y=65; int z=20; 
	
	
	
	public  static int add (int a, int b) {
		 return a+b;
		 
		
	}
	
 public static double add(double l, double m, double n)
{        return   l+m+n;

} 
public static int add(int x, int y, int z)
{ 
	return x+y+z;

		}
public static void main(String [] arg)
{ 
	int result1=add (10, 20);
	
	System.out.println("hello");

	System.out.println(result1);
} 

}

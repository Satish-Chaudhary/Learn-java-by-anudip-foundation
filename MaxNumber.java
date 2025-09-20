public class MaxNumber{
	public static void main(String [] args){

	int x=43,y=21,z=75;

	if(x>y && x>z)
	{
 	  System.out.print(x + " is greater than " + y+ " and " + z);
	}
	else if(y>x && y>z)
	{
	  System.out.print(y + " is greater than " + x +" and " + z);
	}
	else
	{
	  System.out.print(z + " is greater than " + x + " and " + y);	
	}

}

}
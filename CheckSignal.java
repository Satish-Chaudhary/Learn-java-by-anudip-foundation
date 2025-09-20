public class CheckSignal
{
	public static void main(String[] args)
	{
	String light = "green";

	if(light=="red")
	{
		System.out.print("Light " + light + " Car Stop.");

	}
	else if(light=="yellow")
	{
		System.out.print("Light " + light + " Car Start.");

	}
	else
	{
		System.out.print("Light " + light + " Go to Destination.");

	}


	}

}
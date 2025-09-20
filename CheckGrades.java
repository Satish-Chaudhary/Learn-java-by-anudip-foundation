public class CheckGrades
{
	public static void main(String[] args)
	{
	int marks = 5;

	if(marks>=80 && marks<=100)
	{
		System.out.print("A Grade.");

	}
	else if(marks>=60 && marks<80)
	{
		System.out.print("B Grade.");

	}
	else if(marks>=30 && marks<60)
	{
		System.out.print("C Grade.");

	}
	else
	{
		System.out.print("Failed !");
	
	}


	}

}
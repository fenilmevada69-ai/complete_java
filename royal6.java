import java.util.Scanner;
public class royal6
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a : ");
		int a = sc.nextInt();
		System.out.print("Enter b : ");
		int b = sc.nextInt();
		System.out.println("1. Addition");
		System.out.println("2. Subtraction");
		System.out.println("3. Multiplication");
		System.out.println("4. Division");
		System.out.print("Enter your choice : ");
		int choice = sc.nextInt();
		switch(choice) 
		{
			case 1 : 
				System.out.println("Addition of " + a + " and " + b + " is " + (a+b));
				break;
			case 2 : 
				System.out.println("Subraction of " + a + " and " + b + " is " + (a-b));
				break;
			case 3 : 
				System.out.println("Multiplication of " + a + " and " + b + " is " + (a*b));
				break;
			case 4 : 
				System.out.println("Division of " + a + " and " + b + " is " + (a/b));
				break;
			default :
				System.out.println("Enter valid choice");
				break;
		}
		sc.close();
	}
}
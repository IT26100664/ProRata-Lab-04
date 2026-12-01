import java.util.Scanner;

public class  IT26100664Lab4Q3{
	
	public static void main(String[] args){
		
		//declare the variable
		int number;
		String result;
		
		//create a Scanner object to read input
		Scanner input = new Scanner(System.in);
		
		//promt the user to enter a number
		System.out.print("Enter the number :");
		number = input.nextInt();
		
		//determine wether the number is positive or negative or zero
		result = (number > 0) ? "The number is : Positive" :
		         (number < 0) ? "The number is : Negative" :
				"The number is : Zero";
				
		//print the result
	    System.out.print(result);
		
	
	}
}
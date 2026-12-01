import java.util.Scanner;

public class IT26100664Lab4Q1{
	
	public static void main(String[] args){
		//declar the variable
		int number ;
		
		//create a Scanner object to read input
		Scanner input = new Scanner(System.in);
		
		//promt the user to enter a number
		System.out.print("Enter a number :");
		number= input.nextInt();
		
		//determine wether the number is positive or negative or zero
		if (number>0){
		System.out.print("The number is: Positive");}
		else if (number<0){
		System.out.print("The number is: Negative");}
		else{
			System.out.print("The number is Zero");
		}
	}
}
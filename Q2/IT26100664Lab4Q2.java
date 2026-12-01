import java.util.Scanner;

public class  IT26100664Lab4Q2{

    public static void main(String[] args){
		
		//declare theriable
		double exammarks,labsubmisson,examprecentage,labprecentage,finalmarks;
		
		//create a Scanner object to read input
		Scanner input = new Scanner(System.in);
	
		//promt user to input
		System.out.print("Please enter exam marks (out of 100):");
		exammarks=input.nextDouble();
		
		//validate exam marks
		if (exammarks<0 || exammarks>100){
			System.out.print("invalid input for exam marks. Terminating program");
		return;}//exit the program
		
		//promt user to input
		System.out.print("Please enter lab submission marks (out of 100):");
		labsubmisson=input.nextDouble();
		
		//validate lab marks
		if (labsubmisson<0 || labsubmisson>100){
			System.out.print("invalid input for labsubmisson marks. Terminating program");
		return;}//exit the program
		
		//promt user to input
		System.out.print("Please enter the precentage given for the exam:");
		examprecentage = input.nextDouble();
		
		//promt user to input
		System.out.print("Please enter the precentage given for the lab submission:");
	    labprecentage = input.nextDouble();
		
		//valid that precentage add up to 100
		if(examprecentage + labprecentage != 100){
			System.out.println("The precentage must add up to 100. terminal program");
			return;}//exit the program
		
		//calculate the final marks
	    finalmarks = (exammarks * examprecentage / 100) + (labsubmisson * labprecentage / 100);
		
		//output the result
		System.out.println();
		System.out.println("Final Exam mark is : " + finalmarks);
		
		
	}
}
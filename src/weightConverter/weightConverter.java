package weightConverter;

import java.util.Scanner;

public class weightConverter {

	public static void main(String[] args) {
		// WEIGHT CONVERSION PROGRAM
		
		// DEcalre variables
		
		// welcome messsage
		
		//prompt user choice
		
		//option 1 > lbs to kgs
		
		//option 2 > kgs to lbs
		
		// else > thats not a choice
		
		double kg;
		double lbs;
		
		System.out.println("Hello and welcome to my weight conversion program");
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Would you like to select option 1, to convert pounds to kilograms,\nor option 2 to convert Kilograms to pounds");
		String option = scanner.nextLine();
		System.out.println("What is the weight you wish to convert?");
		double weight = scanner.nextInt();
		scanner.nextLine();
		
		scanner.close();
		
		if(option.contains("1") && option.contains("2")) {
			System.out.println("please pick one option not two");
		}
		else if(option.contains("1")) {// could potentially do option.trim().equals();?
			kg = weight * 0.45359237;
			System.out.printf("%.2f kg", kg);
		}
		else if(option.contains("2")) {
			lbs = weight * 2.20462262;
			System.out.printf("%.2f lbs", lbs);
		}
		else{
				System.out.println("That's not a choice, Please pick 1 or 2");
			}
			
		}
		

	}


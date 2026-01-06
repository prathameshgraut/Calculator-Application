package Java_Calculator;

import java.util.Scanner;

public class Main extends Calculator{

	public static void main(String[] args) {
		
		while(true) {
			
			System.out.println("\n\n~~~~~~~~~~~~~~~[ Calculator Application ]~~~~~~~~~~~~~~~\n1.Addition.\n2.Substraction.\n3.Multiplication.\n4.Division.\n5.Modules.\n6.Exit.");
			Scanner sc = new Scanner(System.in);
			int ch=0;
			System.out.print("\nEnter A Choice :");
			ch=sc.nextInt();
			
			switch(ch) {
			case 1:
				System.out.println("\n\n||----------------- Perfomed Addition -----------------||");
				Addition();
				break;
				
			case 2:
				System.out.println("\n\n||----------------- Perfomed Substraction -----------------||");
				Substraction();
				break;
				
			case 3:
				System.out.println("\n\n||----------------- Perfomed Multiplication -----------------||");
				Multiplication();
				break;
				
			case 4:
				System.out.println("\n\n||----------------- Perfomed Division -----------------||");
				Division();
				break;
				
			case 5:
				System.out.println("\n\n||----------------- Perfomed Modules -----------------||");
				Modules();
				break;
				
			case 6:
				System.out.println("Exit Of Calculator....!");
				return;
				
			default :
				System.out.println("Invalid Choice");
				break;
			}
		}
	}

}

package Java_Calculator;

import java.util.Scanner;

public class Calculator {
	
	public static void Addition() {
		System.out.print("Enter First Number :");
		int num1;
		Scanner sc = new Scanner(System.in);
		num1=sc.nextInt();
		System.out.print("Enter Second Number :");
		int num2;
		num2=sc.nextInt();
		int addition=num1+num2;
		System.out.print(num1+"+"+num2+"="+addition);
	}
	
	public static void Substraction() {
		System.out.print("Enter First Number :");
		int num1;
		Scanner sc = new Scanner(System.in);
		num1=sc.nextInt();
		System.out.print("Enter Second Number :");
		int num2;
		num2=sc.nextInt();
		int Substraction=num1-num2;
		System.out.print(num1+"-"+num2+"="+Substraction);	}
	
	public static void Multiplication() {
		System.out.print("Enter First Number :");
		int num1;
		Scanner sc = new Scanner(System.in);
		num1=sc.nextInt();
		System.out.print("Enter Second Number :");
		int num2;
		num2=sc.nextInt();
		int Multiplication=num1*num2;
		System.out.print(num1+"x"+num2+"="+Multiplication);
	}
	
	public static void Division() {
		System.out.print("Enter First Number :");
		int num1;
		Scanner sc = new Scanner(System.in);
		num1=sc.nextInt();
		System.out.print("Enter Second Number :");
		int num2;
		num2=sc.nextInt();
		int Division=num1/num2;
		System.out.print(num1+"/"+num2+"="+Division);
	}
	
	public static void Modules() {
		System.out.print("Enter First Number :");
		int num1;
		Scanner sc = new Scanner(System.in);
		num1=sc.nextInt();
		System.out.print("Enter Second Number :");
		int num2;
		num2=sc.nextInt();
		int Modules=num1*num2;
		System.out.print(num1+"%"+num2+"="+Modules);
	}

}

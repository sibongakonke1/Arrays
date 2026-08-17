package ArraysPractice;

import java.util.Scanner;

import java.util.Scanner;

//Find max from user input

public class MaxFromUserInput {

	public static void main(String[] args) {
			

		System.out.println("Enter 5 numbers ");
		System.out.println("Enter the first number: ");
		Scanner scan=new Scanner(System.in);
		int[] numbers= new int[5];
		
		 
		
		numbers[0]=scan.nextInt();
		
		System.out.println("Enter number 2:");
		numbers[1]=scan.nextInt();
		
		System.out.println("Enter number 3");
		numbers[2]=scan.nextInt();
		
		System.out.println("Enter number 4");
		numbers[3]=scan.nextInt();
		
		System.out.println("Enter number 5");
		numbers[4]=scan.nextInt();
		
		int min=numbers[0];
		int max=numbers[0];
		
		for(int i=0;i<numbers.length;i++) {
			
			if(numbers[i]<min) {
				
				min=numbers[i];
				
				System.out.println("The minimum is "+min);		
			}
			
			if(numbers[i]>max) {
				
				max=numbers[i];
				
				System.out.println("The maximim is "+ max);
			}
			
		}
		
	}
	
}

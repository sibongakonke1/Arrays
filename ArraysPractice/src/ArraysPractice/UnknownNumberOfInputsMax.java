package ArraysPractice;

import java.util.Scanner;

public class UnknownNumberOfInputsMax {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter the number of elements in the array ");
		int arraySize=scan.nextInt();
		
		while(arraySize<=0) {
			System.out.println("Entered input is invalid, try again ");
			arraySize=scan.nextInt();
		}
		
		int[] numbers=new int[arraySize];
		int max=numbers[0];
		
		for(int i=0; i<numbers.length; i++) {
			
			System.out.println("Enter number "+ (i+1)+ ":");
			
			numbers[i]=scan.nextInt();
			
			if(numbers[i]>max) {
				
				max=numbers[i];
			}
			
		}
			
			System.out.println("The numbers in the array are: ");
			
			for(int i=0; i<numbers.length; i++) {
				System.out.println(numbers[i]);
						
			}
			
			System.out.println("Maximum: "+max);
					
		}
		
	
	}



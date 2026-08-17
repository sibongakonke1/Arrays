package ArraysPractice;

//Counting positive numbers from unknown array size, and user ebterd array elements()integers)

import java.util.Scanner;

public class UnknownNumberOfInputsCountPositives {

	public static void main(String[] args) {
		
		Scanner scan= new Scanner(System.in);
		
		System.out.println("Enter array size ");
		int arraySize=scan.nextInt();
		
		while(arraySize<=0) {
			System.out.println("Invalind number entered, try again");
			arraySize=scan.nextInt();
		}
		
		int[] numbers=new int[arraySize];
		int CountPositive=0;
		
		for(int i=0;i<numbers.length;i++) {
			
			System.out.println("Enter number: "+ (i+1)+" :");
			
			numbers[i]=scan.nextInt();
			
			if(numbers[i]>0) {
				CountPositive++;				
			}			
		}
		
		System.out.println("Numbers in the array are: ");
		System.out.println("");
		
		for(int i=0; i<numbers.length;i++) {
		
			System.out.println(numbers[i]);		
		}
		
		System.out.println("Number of positive integers: "+ CountPositive );

	}

}

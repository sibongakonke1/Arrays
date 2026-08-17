package ArraysPractice;

import java.util.Scanner;

public class UnknownUserInput {

	public static void main(String[] args) {
	
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter array size: ");
		
		int arraySize=scan.nextInt();
		while(arraySize<=0) {
			System.out.println("Enter a valind number, greater than 0 ");
			arraySize=scan.nextInt();
		}
		
		
		int[] numbers=new int[arraySize];
		
		System.out.println("Enter numbers in the array");
		
		
		
		for(int i=0; i<numbers.length;i++) {
			System.out.println(" Enter number "+ (i+1)+ ":");		
			numbers[i]=scan.nextInt();		
		};
		
		int positiveNumbers=numbers[0];
		int negativeNumbers=numbers[0];
		int positveCount=0;
		int negativeCount=0;
		int PositiveSum=0;
		int negativeSum=0;
		int largestPositive=numbers[0];
		int largestNegative=numbers[0];
		
		System.out.println("Array numbers are: ");
				
		
		for(int i=0;i<numbers.length;i++) {	
			
			System.out.println(numbers[i]);
			
			if(numbers[i]>0) {
								
				positiveNumbers=numbers[i];
						
				positveCount++;
				
				PositiveSum += positiveNumbers;
				
				if(numbers[i]>largestPositive) {				
				largestPositive=numbers[i];			
			}
			
							
			}
			
			
			if(numbers[i]<0){
				
				negativeNumbers=numbers[i];
										
				negativeCount++;
				
				negativeSum += negativeNumbers; 
				
				if(numbers[i]>largestNegative) {
					largestNegative=numbers[i];
				
				}
				
			}									
		}
		System.out.println("Positive numbers "+ positiveNumbers);
		System.out.println(" Number of Positive Numbers: "+positveCount);
		System.out.println("Positive sum: "+PositiveSum);
		System.out.println("Negative sum: "+negativeSum);
		System.out.println("Largest positive number: "+largestPositive);
		System.out.println("Negative numbers "+ negativeNumbers);
		System.out.println("Number of negative numbers: "+ negativeCount);
		System.out.println("Largest negative number: "+ largestNegative);
				
	}

}

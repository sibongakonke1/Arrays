package ArraysPractice;

import java.util.Scanner;

public class UnknownNumberOfInputsKeepEnteringUntil0 {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter array size: ");
		int arraySize=scan.nextInt();
		
		while(arraySize<=0) {
			System.out.println("Entered number is invalid, try again");
			arraySize=scan.nextInt();
		}
		
		int[] numbers=new int [arraySize];
		int sum=0;
		double average=0;	
		
		
		
		for(int i=0; i<numbers.length;i++) {
					
			System.out.println("Enter number "+(i+1)+ ":");	
			numbers[i]=scan.nextInt();
						
			sum+=numbers[i];
			
			average=(double)sum/numbers.length;	
			}
		
		int minimum= numbers[0];		
		int maximum= numbers[0];
					
		
		System.out.println("Array numbers are: ");
		
		for(int i=0;i<numbers.length; i++) {
			
			System.out.println(numbers[i]);
			
			if(numbers[i]<minimum) {
				minimum=numbers[i];
			}
			
			if(numbers[i]>maximum) {
				maximum=numbers[i];		
			}

			
					
		}
		
		System.out.println("Sum: "+sum);
		System.out.println("Average: "+average);
		System.out.println("Minimum: "+minimum);
		System.out.println("Maximum: "+maximum);
 
	}

}

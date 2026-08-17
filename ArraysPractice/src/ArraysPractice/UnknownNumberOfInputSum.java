package ArraysPractice;

/*Asking the user to enter the size of an array, numbers in the array
 * Calculating the sum from entered numbere.
 * 
*/

import java.util.Scanner; 

public class UnknownNumberOfInputSum {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter the size of the array");
		int arraySize=scan.nextInt();
		
		while(arraySize<=0) {
			System.out.println("invalid number entered, try again. ");
			arraySize=scan.nextInt();
		}
		
		int[] numbers=new int[arraySize];
		
		int sum=0;
		
		
	//for loop to collect array input from user
		for(int i=0; i<numbers.length; i++) {
			
			System.out.println("Enter number "+ (i+1)+":");
			
			numbers[i]=scan.nextInt();
			sum+=numbers[i];			
		}
		
		System.out.println("Elements in the array are: ");
		
		//for loop to print entered array input
		for(int i=0; i<numbers.length;i++) {
			System.out.println(numbers[i]);
			
		}
		
		System.out.println(" ");
		System.out.println("The sum is: "+sum);

	}

}

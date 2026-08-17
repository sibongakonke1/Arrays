package ArraysPractice;

import java.util.Scanner; 

public class UnknownNumberOfInputs {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter the number of elements in the array: ");
		int arraySize=scan.nextInt();
		
		while(arraySize<=0) {
			System.out.println("Enter a valid number, and try again");
			arraySize=scan.nextInt();
		} 
		
		int[] numbers=new int[arraySize];
		
		for(int i=0;i<numbers.length;i++) {
			
			System.out.println("Enter number "+(i+1)+" :");
			
			numbers[i]=scan.nextInt();
							
		}
		
		System.out.println("Numbers in the array are: ");
		
		for(int i=0; i<numbers.length; i++) {
			
			System.out.println(numbers[i]);
			
			
			}
		
		}
	}

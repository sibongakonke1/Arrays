package ArraysPractice;

import java.util.Scanner;

public class FindingMin1 {

	public static void main(String[] args) {

		int[] numbers=new int[5];
		
		System.out.println("Please enter 5 numbers ");
		System.out.println("Please enter the First number ");
		
		Scanner scan=new Scanner(System.in);
		
		
		numbers[0]=scan.nextInt();
		
		System.out.println("Enter number 2");
		numbers[1]=scan.nextInt();
		
		System.out.println("Enter number 3");
		numbers[2]=scan.nextInt();
		
		System.out.println("Enter number 4");
		numbers[3]=scan.nextInt();
		
		System.out.println("Enter number 5");
		numbers[4]=scan.nextInt();
		
		int min=numbers[0];
		
		for(int i=0;i<numbers.length;i++) {
			
			if(numbers[i]<min) {
				
				min=numbers[i];	
				
				System.out.println("Minimum: "+ min);
		
			}
			
		}
		
	}

}

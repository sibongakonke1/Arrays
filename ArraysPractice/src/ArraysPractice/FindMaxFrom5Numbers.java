package ArraysPractice;


//Counting sum for user input

import java.util.Scanner;

public class FindMaxFrom5Numbers {

	public static void main(String[] args) {

		int[] numbers=new int[5];
		int sum=0;
		
		System.out.println("Please enter 5 numbers ");
		System.out.println("Enter number 1: ");
		Scanner scan=new Scanner(System.in);
		numbers[0]=scan.nextInt();
		
		System.out.println("Enter number 2: ");
		numbers[1]=scan.nextInt();
		
		System.out.println("Enter number 3: ");
		numbers[2]=scan.nextInt();
		
		System.out.println("Enter number 4: ");
		numbers[3]=scan.nextInt();
		
		System.out.println("Enter number 5: ");
		numbers[4]=scan.nextInt();
		
		for(int i=0;i<numbers.length;i++) {
			
			sum+=numbers[i];
		}
		
		System.out.println("The sum is: "+sum);
		
	}

}

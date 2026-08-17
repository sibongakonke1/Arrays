package ArraysPractice;

import java.util.Scanner;

public class UserInputMinMaxAveSum {

	public static void main(String[] args) {
		
		int[] numbers=new int[5];
		
		System.out.println("Please enter 5 numbers ");
		System.out.println("Enter the 1st number: ");
		Scanner scan= new Scanner(System.in);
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
		int max=numbers[0];
		int sum=0;
		double average=0;
		
		for(int i =0; i<numbers.length;i++){
			
			if(numbers[i]<min) {				
				min=numbers[i];
			}
			
			if(numbers[i]>max) {
				max=numbers[i];
			}
			
			sum+=numbers[i];
			
			average= (double)sum/numbers.length;
			
			
		}
		
		System.out.println("Minimum: "+ min);
		System.out.println("Maxinun: "+ max);
		System.out.println("Sum: "+sum);
		System.out.println("Average: "+average);

	}

}

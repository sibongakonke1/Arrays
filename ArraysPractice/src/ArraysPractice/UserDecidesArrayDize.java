package ArraysPractice;
import java.util.Scanner;

public class UserDecidesArrayDize {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("How many numbers would you like to enter?: ");
		int ArraySize= scan.nextInt();
		
		int[] numbers=new int[ArraySize];
			
		for(int i=0;i<numbers.length;i++) {	
				
			System.out.println("Enter number "+(i+1)+ " :");
			
			numbers[i]=scan.nextInt();								
		}
		
		System.out.println("The numbers entered are: ");
		
		for (int i=0; i<numbers.length;i++) {
			
			System.out.println(numbers[i]);
		}

	}

}

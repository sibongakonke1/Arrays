package ArraysPractice;

public class EvenNumbers {

	public static void main(String[] args) {
		
		int[] numbers= {3, 8, 12, 7, 15, 20, 4};
		int even=numbers[0];
		
	System.out.println("Even numbers are as follows: ");
		
		for(int i=0; i<numbers.length; i++) {
			
			if(numbers[i]%2==0){			
				even=numbers[i];		
				System.out.println(even);
			}
		
		}
		
	}
	
}



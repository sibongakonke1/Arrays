package ArraysPractice;

public class CountEvenAndOdd {

	public static void main(String[] args) {

		int[] numbers={3, 8, 12, 7, 15, 20, 4, 9};
		
		
		int countEven=0;
		int countOdd=0;
		
		for(int i=0; i<numbers.length; i++){
			
			if(numbers[i]%2==0) {
				countEven++;				
			}
			
			if(numbers[i]%2!=0) {
				countOdd++;	
				
			}
		}
		
		System.out.println("Even numbers: "+countEven);
		System.out.println("Odd Numbers: "+countOdd);

	}

}

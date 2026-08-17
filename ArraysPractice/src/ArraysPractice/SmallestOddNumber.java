 package ArraysPractice;

public class SmallestOddNumber {

	public static void main(String[] args) {
		
		int[] numbers = {12, 7, 15, 3, 20, 9, 5};
		
		int smallerstOddNumber=numbers[0];
		
		for(int i=0;i<numbers.length; i++) {	
			
			if(numbers[i]%2!=0){
				
			if(numbers[i]<smallerstOddNumber) {
				
				smallerstOddNumber=numbers[i];
				
			}
			
			}
			
		}
		
		System.out.println("Smallest odd  number "+smallerstOddNumber);


	}

}

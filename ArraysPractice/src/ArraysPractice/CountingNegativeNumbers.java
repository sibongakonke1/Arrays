package ArraysPractice;

public class CountingNegativeNumbers {

	public static void main(String[] args) {
		
		int[] numbers = {5, -3, 8, -10, 7, -2, -6, 12};
		int negativeNumbers= numbers[0];
		int count=0;
		
		for(int i=0;i<numbers.length;i++) {
			
			if(numbers[i]<0) {			
				negativeNumbers=numbers[i];
				
				System.out.println(negativeNumbers);
				
				count++;
							
			}
					
			
		}
		
		System.out.println("The are "+count+" negative numbers");

	}

}

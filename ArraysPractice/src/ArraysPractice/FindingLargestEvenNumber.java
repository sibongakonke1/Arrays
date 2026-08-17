package ArraysPractice;

public class FindingLargestEvenNumber {

	public static void main(String[] args) {
		
		int[] numbers= {4, 17, 22, 9, 30, 15, 8};
		
		int largestEvenNumber=numbers[0];
		
		for(int i=0; i<numbers.length; i++) {
			
			if(numbers[i]%2==0) {
			
				if (numbers[i]>largestEvenNumber) {
					
					largestEvenNumber=numbers[i];
				}
								
			}
		}
		
		System.out.println("The largest even umber is "+ largestEvenNumber);
	}

}

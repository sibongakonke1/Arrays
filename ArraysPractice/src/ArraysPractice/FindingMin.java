package ArraysPractice;

//Looping through the array to find the mini mum value

public class FindingMin {
	//An array to find 
	public static void main(String[] args) {
		
		int[] numbers={25, 12, 7, 30, 4, 18};
		
		int min= numbers[0];
		
		for (int i=1; i<numbers.length;i++) {
			
			if(numbers[i]<min) {
				
				min=numbers[i];
					
			}
					
		}

		System.out.println("The mininum value is"+min);

	}

}

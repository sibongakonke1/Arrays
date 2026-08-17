package ArraysPractice;

//Finding the largest negative number

public class LargestNegativeNumbers {

	public static void main(String[] args) {
		
		int[] numbers= {-10, 5, -3, 8, -20, -1};
		
		int LargestNegative=numbers[0];
	
		for(int i=0; i<numbers.length; i++) {
			
			if(numbers[i]<0) {
				
				if(numbers[i]>LargestNegative) {
					
					LargestNegative=numbers[i];
				}
		
				}
							
			}
		
			System.out.println(LargestNegative);
		}

	}



package ArraysPractice;

//Finding the maximum value in an array

public class FindingMax {

	public static void main(String[] args) {
		
		//create an array
		int[] numbers= {10, 5, 8, 2, 15, 3};
		
		// create a variable of an integer to store the element in the fist index we will be using to compare
		
		int maximum=numbers[0];
	
		//Loop through the array using a for loop
		
		for(int i=1; i<numbers.length;i++) {
			
		//comparing and updating the maximum value while looping
			
			if(numbers[i]>maximum) {
				
				maximum=numbers[i];	
				
				
			}
			
		}
		System.out.println(maximum);

	}

}

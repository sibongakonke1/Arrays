package ArraysPractice;

//Using a for loop to find the min value

public class ArraysPractice {

	public static void main(String[] args) {
		 
		int[] numbers= {100, 14, 16, 17, 20, 30};
		
		int min= numbers[0];
		
		//Looping through an array to find min value;
	
		for(int i=0; i<numbers.length;i++) {
			
			if(numbers[i]<min) {	
			
				min= numbers[i];	
							
	}	

	}
		System.out.println("The minimum value is: "+ min);

	}
	
}

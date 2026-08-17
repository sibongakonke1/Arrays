package ArraysPractice;

public class CoutingPositiveNumbers {

	public static void main(String[] args) {
		
		int[] numbers= {-5, 10, -2, 8, 0, 15, -7};
		
		int positive=numbers[0];
		int count=0;
		
		for(int i=0;i<numbers.length;i++){
			
			if(numbers[i]>0) {
				
				positive=numbers[i];
				
				System.out.println(positive);
				count++;
			
			}
		   
		}

		System.out.println("There are "+ count+" positive numbers");

	}

}

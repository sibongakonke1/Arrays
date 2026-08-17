package ArraysPractice;

public class OddNumbers {

	public static void main(String[] args) {
		
		int[] numbers= {11, 4, 7, 9, 20, 6, 13};	
		int odd=numbers[0];
		
		System.out.println("Odd numbers are as follows: ");
		for(int i=0; i<numbers.length;i++) {
			
			if(numbers[i]%2!=0) {
			
				odd=numbers[i];
				System.out.println(odd);
		
			}
			
		}
		

	}

}

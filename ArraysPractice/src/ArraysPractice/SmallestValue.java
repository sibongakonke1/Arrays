package ArraysPractice;

//Finding minumum value in an array

public class SmallestValue {
	
	public static void main (String[] args) {
	
	int[] numbers= {10, 5, 15, 20, 25};
	int min=numbers[0];
	
	for(int i=0; i< numbers.length;i++) {
			
		if(numbers[i]<min) {
			min=numbers[i];
		}		
	}
	
	System.out.println(" The minimum valu is "+ min);
}
}
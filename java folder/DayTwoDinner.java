public class DayTwoDinner{
	public static void main (String[] args){
	int [] numbers = {2, 7};
	int [] packs = {5,9};
	System.out.println(Largest(numbers));
	System.out.println("The second largest number  in this array is : " + Largest(numbers,packs));
	}
	
	public static int Largest(int [] number){
	int largest = 0;
	for (int index = 0; index< number.length; index++){
		if (number[0] > number[1] )
			 return number[1];
	}
			return number[0];	
	}

	public static int Largest(int [] number, int[] pack){
	int index = 0;
	for ( index = 0; index< number.length; index++){
		for (int count = 0; count< pack.length; count++){
		if (number[index] > pack[count] )
			 return pack[count];
	}
				
	}

	return number[index];
}
}

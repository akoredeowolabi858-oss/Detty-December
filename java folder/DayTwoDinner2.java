public class DayTwoDinner2{
	public static void main (String[] args){
	int [] numbers = {2, 7, -8, -5, -9};
	System.out.println("the negative numbers in this array is: " + Largest(numbers));
	}
	
	public static int Largest(int [] number){
	int count = 0;
	
	for (int index = 0; index< number.length; index++){
	if(number[index] < 0){
		count+=1;
	}
	}
	
	return count;
	}
	}

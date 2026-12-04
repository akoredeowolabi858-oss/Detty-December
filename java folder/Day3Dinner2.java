public class Day3Dinner2{

	public static void main(String...args){
	int count =10;
	int counter = 0;
		int counter1= 1;	
	for(int index= 0; index< count; index++){
	System.out.print(counter + " ");
	int temp = counter + counter1;
	counter = counter1;
	counter1= temp;
	
	}
	System.out.println(counter1);
	}

}

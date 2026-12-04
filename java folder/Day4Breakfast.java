public class Day4Breakfast{
	public static void main(String[] args){
	int count = 0;
	String text = "kodex";
	for(int index = 0; index< text.length(); index++){
	if(text.charAt(index) %2 == 0){
	count+=1;
	}
	
	}
	
	
	System.out.println(count);
	}



}

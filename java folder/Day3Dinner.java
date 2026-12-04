public class Day3Dinner{
	public static void main(String[] args ){
	int count= 0;
		String word =("victor is most foolish person that i know");
		
	
	
	
	 String[] result = new String[8];
        result[0] = "";
        int wordIndex = 0;

        for(int index = 0; index < word.length(); index++){
            if(word.charAt(index) == ' '){
                wordIndex++;
                result[wordIndex] = "";
            } else {
                result[wordIndex] += word.charAt(index);
            }
        }
		
			
		for(int index = 0; index <= result.length(); index++){
			if(result[index]> 5){
				count+=1;
			}
		
		System.out.println(count);	
	}
	}
}

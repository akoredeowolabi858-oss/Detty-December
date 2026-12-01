import java.util.Scanner;
public class Numbers{
	public static void main(String...args){
	String result= "";
	
		Scanner input = new Scanner(System.in);
		for(int index =0; index>=0; index++ ){
		
		System.out.print("Enter numbers(enter 22 to end ): ");
		
		int count = input.nextInt();
		
		if(count < 0 || count > 15 ){
		System.out.println("inavlid numbers");
		
		}
		 if (count == 22 ){
		System.out.println("operation terminated");
		break;
		
		}
		if (count >0 && count <15){
		
		for(int asterik = 1; asterik <= count; asterik++){
			
		result+="*";
		
	}
	
	}
	

		result += "\n";
	
	
}
	
	
	
	System.out.print(result);
	
	}
	
}






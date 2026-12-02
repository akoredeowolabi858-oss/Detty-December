import java.util.Scanner;
public class DayTwoLunch2{
	public static void main(String...args){
	Scanner input = new Scanner(System.in);
	int guess = 7;
	for(int count = 0; count >= 0; count ++){
	
	System.out.print("enter number : ");
	int num = input.nextInt();
	if(num < guess ){
	System.out.println(" THE NUMBER INPUTED IS LOWER THAN THE  GUESS");
	}
	if(num > guess){
	
	System.out.println("THE NUMBER INPUTED IS HIGHER THAN THE  GUESS");
	}
	if (num == guess){
	System.out.println("CONGRATULATIONS YOU PASSED");
	break;
	} 
	}
	
	
	
	
	
	
	
}
}

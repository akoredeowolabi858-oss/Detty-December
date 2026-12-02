import java.util.Scanner;
public class DayTwoLunch{
	public static void main(String...args){
	
	Scanner input = new Scanner(System.in);
	System.out.print("enter number : ");
	int num = input.nextInt(); 
	if(num%2 != 0 && num %3 != 0 && num %5 != 0 && num %7 != 0 ){
	for(int count = 2; count <= num; count++){
	
	int divisor;
	for( divisor = 2; divisor <= count; divisor++){
	if (count %divisor == 0)
	break;
	
	
	}
	if (divisor == count ){
	System.out.println( count );
	}
	}
	}
	else {

	System.out.println("this not a prime number");	
	}
	}


}

import java.util.Scanner;
public class DayO2Breakfast{
public static void main (String...args){
Scanner input = new Scanner(System.in);
System.out.print("enter numbers of petals: ");
int first = input.nextInt();
System.out.print("Enter numbers of petals: ");
int second = input.nextInt();

System.out.print("your relationship status is" +" "+ Relationship(first,second));
System.out.println();
}


public static boolean Relationship(int num, int num2){
if (num%2==0 && num2 % 2!= 0){
return true;

}
else if (num % 3 == 0 && num2 % 2 ==0){
return true;
}
else {
return false;
}

}
}

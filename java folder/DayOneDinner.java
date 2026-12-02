import java.util.Scanner;

public class Logistics{
public static void main (String...args){
Scanner input =  new Scanner(System.in);
System.out.print("enter collection rate: ");
int amount = input.nextInt();

System.out.print("the rider payment amount is equal to " + Calculator(amount));
System.out.println();
}



public static int Calculator(int percent){
int result =0;
if (percent < 50){
return result = percent * 160 +5000;
}
else if (percent >=50 && percent <=59){
return result = percent *200 + 5000;
}
else if (percent >=60 && percent <= 69){
return result = percent *250 + 5000;
}
else if (percent >= 70){
return result = percent * 500 + 5000;
}
return result;
}

}

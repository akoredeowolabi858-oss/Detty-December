
import java.util.Scanner;
public class DayTwoLunch3{

				public static void main(String...args){

				Scanner input = new Scanner(System.in);
						int balance =1000 ;
						int choice = 0;
						int depositAmount;
						int withdrawalAmount;
					while(choice != 4){
					System.out.print("\n============= welcome to Atm  ========\n1.Deposit\n2. Withdraw\n3.check Balance\n4. Exit\n\nChoose an option: ");



						choice = input.nextInt();
						switch(choice){
							case 1: System.out.print("\nHow much do you want to deposit: ");
						depositAmount = input.nextInt();
						balance += depositAmount;
						System.out.println("\nDeposit successful!!");
						break;
						
							case 2: System.out.print("How much do you want to withdraw: ");
						withdrawalAmount = input.nextInt();
						if (withdrawalAmount<=balance){
							balance -= withdrawalAmount;
							System.out.println("\nWithdrawal Successful!!");
						}

						else{
						      System.out.println("\nInsufficient Balance");
						}
							break;
							case 3:	System.out.println("Your balance is "+ balance + " Naira");
								break;
							case 4: System.out.println("\nExiting Atm machine...\n thanks for using KODEX bank");
								break;





}

}
}
}









balance = 1000
choice = 0

while choice != 4:
    print("""============= welcome to Atm  ========
    1. Deposit
    2. Withdraw
    3. check Balance
    4. Exit""")
    
    choice = int(input("\nChoose an option: "))
    
    match choice:
        case 1:
            deposit_amount = int(input("\nHow much do you want to deposit: "))
            balance += deposit_amount
            print("\nDeposit successful!!")
            
        case 2:
            withdrawal_amount = int(input("How much do you want to withdraw: "))
            if withdrawal_amount <= balance:
                balance -= withdrawal_amount
                print("\nWithdrawal Successful!!")
            else:
                print("\nInsufficient Balance")
                
        case 3:
            print(f"Your balance is {balance} Naira")
            
        case 4:
            print("\nExiting Atm machine...\n thanks for using")


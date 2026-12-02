guess = 7

while True:
    num = int(input("enter number : "))
    
    if num < guess:
        print("THE NUMBER INPUTED IS LOWER THAN THE GUESS")
    elif num > guess:
        print("THE NUMBER INPUTED IS HIGHER THAN THE GUESS")
    else:
        print("CONGRATULATIONS YOU PASSED")
        break


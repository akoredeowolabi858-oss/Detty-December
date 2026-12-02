result = ""

while True:
    count = int(input("Enter numbers(enter 22 to end ): "))
    
    if count < 0 or count > 15:
        print("inavlid numbers")
        
    if count == 22:
        print("operation terminated")
        break
        
    if count >0 and count < 15:
        result += "*" * count
        
    result += "\n"

print(result, end="")


num = int(input("enter number : "))

if num % 2 != 0 and num % 3 != 0 and num % 5 != 0 and num % 7 != 0:
    for count in range(2, num + 1):
        for divisor in range(2, count + 1):
            if count % divisor == 0:
                break
        if divisor == count:
            print(count)

else : print("this is not a prime number")

            
            
else: print(f"{num} is not a primme number")


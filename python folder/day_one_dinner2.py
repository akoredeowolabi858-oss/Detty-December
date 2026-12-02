num = int(input("Enter number of guests: "))

pizza_size = 0
price_per_box = 0
num_of_boxes = 0
remaining = 0
price = 0

print("Enter Type of Pizza")
print("1. Sapa Size")
print("2. Small Money")
print("3. Big Boys")
print("4. Odogwu")

choice = int(input("Enter your Choice: "))

if choice == 1:
    pizza_size = 4
    price_per_box = 2500
elif choice == 2:
    pizza_size = 6
    price_per_box = 2900
elif choice == 3:
    pizza_size = 8
    price_per_box = 4000
elif choice == 4:
    pizza_size = 12
    price_per_box = 5200
else:
    print("Invalid input")

if pizza_size != 0:
    if num % pizza_size == 0:
        num_of_boxes = num // pizza_size
    else:
        num_of_boxes = (num // pizza_size) + 1

    remaining = (num_of_boxes * pizza_size) - num
    price = num_of_boxes * price_per_box

    print(f"\nThe Amount of boxes of pizza that should be bought is {num_of_boxes}")
    print(f"The remaining slices would be {remaining}")
    print(f"The total price is {price}")


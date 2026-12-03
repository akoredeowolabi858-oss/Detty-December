def Relationship(num, num2):
	if (num%2==0 && num2 % 2!= 0):
		return true
		
	elif (num % 3 == 0 && num2 % 2 ==0):
		return true
		
	else :
		return false
		
		
first = int(input("enter numbers of petal: "))
second = int(input("enter numbers of petal: "))

print(Relationship(first,second))

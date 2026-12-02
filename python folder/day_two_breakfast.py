def Relationship(num, num2):
	if (num%2==0 and num2 % 2!= 0):
		return true
		
	elif (num % 3 == 0 and num2 % 2 ==0):
		return True
		
	else :
		return False
		
		
first = int(input("enter numbers of petal: "))
second = int(input("enter numbers of petal: "))

print("your relationship status is " , Relationship(first,second))

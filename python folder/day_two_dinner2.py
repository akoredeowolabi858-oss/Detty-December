

	
	
def Largest( number):
	count = 0
	
	for index in range(0, len(number)): 
		if(number[index] < 0):
			count+=1
	
	
	
	return count
	
numbers = [2, 7, -8, -5, -9]
print("the negative numbers in this array is: " , Largest(numbers))

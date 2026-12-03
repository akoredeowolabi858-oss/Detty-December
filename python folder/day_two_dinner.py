def SecondlargestOne(number) :
    
	for index in range(0, len(number)):
		if (number[0] > number[1]):
			return number[1]
        
    
	return number[0]


def SecondlargestTwo(number, pack):
	index = 0
	for index in range (0, len(number)):
		for count in range (0, len(pack ) ):
			if (number[index] > pack[count]) :
				return pack[count]
        
    
    
	return number[index]


numbers = [2, 7]
packs = [5,9]
    
print( SecondlargestOne(numbers))
print("The second largest number in this array is : " , SecondlargestTwo(numbers, packs))




	
	

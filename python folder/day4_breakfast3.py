def find_index( num,  target) :
	for index in range(len(num)) :
		if (num[index] == target) :
			return index
            
        
	return -1
    

numbers = [10, 20, 30, 45, 50]
print(find_index(numbers, 30))
print(find_index(numbers, 99))


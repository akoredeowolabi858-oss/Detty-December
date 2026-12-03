def equivalent(number):
	result= []
	for index in number:
		if index % 2 == 0:
			result.append(True)
		else:
			result.append(False)
	return result		
numbers = [1,2,3,4,5]
print(equivalent(numbers))

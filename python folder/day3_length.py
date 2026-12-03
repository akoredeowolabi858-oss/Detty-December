def length_of(word):
	result= []
	for letter in word:
		length = len(letter)
		if length>0:
			result.append(length)
			
	return result
test = ["apple", "basket", "cucumber"]
print(length_of(test))

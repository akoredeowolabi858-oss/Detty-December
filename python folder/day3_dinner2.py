count =10
 
counter = 0
counter1= 1	
for index in range(0, count):
		print(counter )
		temp = counter + counter1
		counter = counter1
		counter1= temp
	
	
print(counter1)

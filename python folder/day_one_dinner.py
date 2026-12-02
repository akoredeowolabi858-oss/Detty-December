def calculator(percent):
	
	if (percent < 50):
		return  percent * 160 +5000

	elif (percent >=50 and percent <=59):
		return  percent *200 + 5000

	elif (percent >=60 and percent <= 69):
		return  percent *250 + 5000

	elif (percent >= 70):
		return  percent * 500 + 5000


amount = int(input("enter collection rate:"))
print(calculator(amount))

sentence = "You will have money."

words = sentence.split(" ")




count = 0

for word in words:
    if len(word) > 5:
        count += 1

print("The Length of the words in " + sentence + "is "+ count)


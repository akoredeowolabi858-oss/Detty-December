

def reverseArrays(texts) :
    reverse = []
    for index in (len(texts )- 1,-1,-1):
        reverse.append(texts[index])
    
    return reverse

name = ["owolabi", "kodex", "korede"]
print(reverseArrays(name))

def to_upper(text):
	case=""
	lower="abcdefghijklmnopqrstuvwxyz"
	upper="ABCDEFGHIJKLMNOPQRSTUVWXYZ"
	
	for letter in text:
		if letter in lower:
			case+=upper[lower.index(letter)]
		else:
		    case+=letter
			
	return case;
text = input("enter word to be changed to uppercase: ")	
print(to_upper(text))

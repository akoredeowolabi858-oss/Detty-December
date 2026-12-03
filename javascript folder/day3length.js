function length_of(word){
	let result= [];
	for(letter of word){
		let length = letter.length
		if (length>0){
			result.push(length)
			}
		}	
	return result
	}
let test = ["apple", "basket", "cucumber"];
console.log(length_of(test));


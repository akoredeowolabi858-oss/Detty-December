

	let numbers = [2, 7, -8, -5, -9];
	console.log("the negative numbers in this array is: " + Largest(numbers));
	
	
	function Largest( number){
	let count = 0;
	
	for (let index = 0; index< number.length; index++){
	if(number[index] < 0){
		count+=1;
	}
	}
	
	return count;
	}

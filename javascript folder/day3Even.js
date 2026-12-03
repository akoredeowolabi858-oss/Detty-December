function equivalent(number){
	let result= [];
	for(let index of number){
		if (index % 2 == 0){
			result.push(true)
			}
		else{
			result.push(false)
			}
		}	
	return result;		
}
let numbers = [1,2,3,4,5];
console.log(equivalent(numbers))

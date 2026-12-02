const prompt = require("prompt-sync")();
let guess = 7;
	for(let count = 0; count >= 0; count ++){
	
	let num = Number(prompt("enter number : "));
	
	if(num < guess ){
	console.log(" THE NUMBER INPUTED IS LOWER THAN THE  GUESS");
	}
	if(num > guess){
	
	console.log("THE NUMBER INPUTED IS HIGHER THAN THE  GUESS");
	}
	if (num == guess){
	console.log("CONGRATULATIONS YOU PASSED");
	break;
	} 
	}
	
	
	
	
	
	
	


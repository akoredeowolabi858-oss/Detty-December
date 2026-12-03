const prompt = require("prompt-sync")();
	let num = Number(prompt("enter number : "));
	
	if(num%2 != 0 && num %3 != 0 && num %5 != 0 && num %7 != 0 ){
	for(let count = 2; count <= num; count++){
	
	let divisor;
	for( divisor = 2; divisor <= count; divisor++){
	if (count %divisor == 0)
	break;
	
	
	}
	if (divisor == count ){
	console.log( count );
	}
	else{
	console.log("this is not prime number");
		
	}
	}
	}

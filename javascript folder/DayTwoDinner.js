
function SecondlargestOne(number) {
    let largest = 0;
    for (let index = 0; index < number.length; index++) {
        if (number[0] > number[1]) {
            return number[1];
        }
    }
    return number[0];
}

function SecondlargestTwo(number, pack) {
    let index = 0;
    for (index = 0; index < number.length; index++) {
        for (let count = 0; count < pack.length; count++) {
            if (number[index] > pack[count]) {
                return pack[count];
            }
        }
    }
    return number[index];
}

let  numbers = [2, 7];
	let  packs = [5,9];
    
    console.log(largestOne(numbers));
    console.log("The second largest number in this array is : " + largestTwo(numbers, packs));




	
	

const sentence = "You will have money.";

const words = sentence.split(" ");


let count = 0;

for (const word of words) {
    if (word.length > 5) {
        count++;
    }
}

console.log("The Length of the words greater than 5 in " + sentence + "is "+ count);

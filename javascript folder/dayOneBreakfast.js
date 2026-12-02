const prompt = require("prompt-sync")();


let first = Number(prompt("enter numbers of petals: "));

let second = Number(prompt("enter numbers of petals: "));

console.log("your relationship status is" +" "+ Relationship(first,second));



function Relationship(num, num2){
if (num%2==0 && num2 % 2!= 0){
return true;

}
else if (num % 3 == 0 && num2 % 2 ==0){
return true;
}
else {
return false;
}
}

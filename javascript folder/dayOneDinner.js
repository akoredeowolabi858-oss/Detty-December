const prompt = require("prompt-sync")();
let amount = Number(prompt("enter collection rate: "));

console.log("the rider payment amount is equal to " + Calculator(amount));





function Calculator( percent){

if (percent < 50){
return  percent * 160 +5000;
}
else if (percent >=50 && percent <=59){
return  percent *200 + 5000;
}
else if (percent >=60 && percent <= 69){
return  percent *250 + 5000;
}
else if (percent >= 70){
return  percent * 500 + 5000;
}
else {
return "inavlid input";
}
}



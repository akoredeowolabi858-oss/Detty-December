const prompt = require("prompt-sync")();



let result = "";

while (true) {
  let count = prompt("Enter numbers(enter 22 to end ): ");
  

  if (count < 0 || count > 15) {
    console.log("inavlid numbers");
  }

  if (count == 22) {
    console.log("operation terminated");
    break;
  }

  if (count > 0 && count < 15) {
  for (let asterik = 0; asterik < count; asterik++){
    result += "*";
  }

  result += "\n";
}
}

console.log(result);


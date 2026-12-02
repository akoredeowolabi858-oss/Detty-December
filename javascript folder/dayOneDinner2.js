const prompt = require("prompt-sync")();
let num =Number(prompt("Enter number of guests: "));
        let pizzaSize = 0;
        let pricePerBox = 0;
        let numOfBoxes = 0;
        let remaining = 0;
        let price = 0;

        console.log("Enter Type of Pizza");
        console.log("1. Sapa Size");
        console.log("2. Small Money");
        console.log("3. Big Boys");
        console.log("4. Odogwu");
        
        let choice  = prompt("Enter your Choice: ");

        if (choice == 1) {
            pizzaSize = 4;
            pricePerBox = 2500;
        }
        else if (choice == 2) {
            pizzaSize = 6;
            pricePerBox = 2900;
        }
        else if (choice == 3) {
            pizzaSize = 8;
            pricePerBox = 4000;
        }
        else if (choice == 4) {
            pizzaSize = 12;
            pricePerBox = 5200;
        }
        else {
            console.log("Invalid input");
        }

        if (pizzaSize != 0) {

            if (num % pizzaSize == 0) {
                numOfBoxes = num / pizzaSize;
            }
            else {
                numOfBoxes = (num / pizzaSize) + 1;
            }

            remaining = (numOfBoxes * pizzaSize) - num;

            price = numOfBoxes * pricePerBox;

            console.log(
                "The Amount of boxes of pizza that should be bought is ",
                numOfBoxes
            );

            console.log("The remaining slices would be ", remaining);

            console.log("The total price is ", price);
           }

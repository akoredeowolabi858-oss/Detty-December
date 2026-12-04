function removeDuplicate(numbers) {
    let original = [];
    let count = 0;

    for (let index = 0; index < numbers.length; index++) {
        let match = 0;
        for (let counter = 0; counter < count; counter++) {
            if (original[counter] === numbers[index]) {
                match++;
            }
        }
        if (match === 0) {
            original.push(numbers[index]);
            count++;
        }
    }

    return original;
}

let numbers =;
console.log(removeDuplicate(numbers));


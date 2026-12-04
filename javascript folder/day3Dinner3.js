let name = ["owolabi", "kodex", "korede"];
console.log(reverseArrays(name));

function reverseArrays(texts) {
    let reverse = [];
    for (let index = texts.length - 1; index >= 0; index--) {
        reverse[texts.length - 1 - index] = texts[index];
    }
    return reverse;
}


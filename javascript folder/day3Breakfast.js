function split_string(word) {
    let result = [""];
    let word_index = 0;

    for (let index = 0; index < word.length; index++) {
        if (word[index] == ' ') {
            word_index += 1;
            result.push("");
        } else {
            result[word_index] += word[index];
        }
    }

    return result;
}

let text = "i love programming very fucking much";
console.log(split_string(text));


def split_string(word):
    result = [""]
    word_index = 0

    for index in range(len(word)):
        if word[index] == ' ':
            word_index += 1
            result.append("")
        else:
            result[word_index] += word[index]

    return result

text = "i love programming very fucking much"
print(split_string(text))


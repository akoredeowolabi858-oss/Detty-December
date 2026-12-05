function findIndex( num,  target) {
        for (let index = 0; index < num.length; index++) {
            if (num[index] == target) {
                return index;
            }
        }
        return -1;
    }

let numbers = [10, 20, 30, 45, 50];
console.log(findIndex(numbers, 30));
console.log(findIndex(numbers, 99));


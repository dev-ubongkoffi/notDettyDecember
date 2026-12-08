let numbers = [5, 10, 25, 40, 55, 60];

let target = 40;

let index = -1;

for (let count = 0; count < numbers.length; count++) {

    if (numbers[count] === target) {

        index = count;

        break;

    }

}

console.log("The number is at index: " + index);

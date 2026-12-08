let firstNumber = 0;
let secondNumber = 1;
let thirdNumber;

console.log(firstNumber + " " + secondNumber + " ");

for (let count = 0; count <= 100; count++) {

    thirdNumber = firstNumber + secondNumber;

    if (thirdNumber > 100) {
        break;
    }

    console.log(thirdNumber + " ");

    firstNumber = secondNumber;
    secondNumber = thirdNumber;
}

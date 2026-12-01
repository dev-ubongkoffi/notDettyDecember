function checkPerfectNumber(number) {

    let sum = 0;

    for (let count = 1; count < number; count++) {

        if (number % count === 0) {

            sum = sum + count;

        }

    }

    return sum === number;

}

console.log(checkPerfectNumber(144));
console.log(checkPerfectNumber(120));
console.log(checkPerfectNumber(28));

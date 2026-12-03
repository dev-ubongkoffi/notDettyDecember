const prompt = require('prompt - sync')();

let secret number = 20;

let guess;


for (let count = 1; count <= 1000; count++) {

    guess = Number(prompt("Guess the secret number: "));

    if (guess === secretNumber) {

        console.log("Congratulations! Your guess is correct.");
        break;

    }

    else if (guess >= 10 && guess < 20) {

        console.log("Your guess is close! But too low");

    }

    else if (guess > 20 && guess <= 40) {

        console.log("Your guess is close! But too high");

    }

    else {

        console.log("You are far away from the answer, try again");

    }

}

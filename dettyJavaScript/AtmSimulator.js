const prompt = require("prompt-sync")();

let balance = 1000;
let choice = 0;
let amount;

while (choice !== 4) {

    console.log("chose option 1. Deposit");
    console.log("chose option 2. Withdraw");
    console.log("chose option 3. Check Balance");
    console.log("chose option 4. Exit");

    choice = Number(prompt("Chose an option: "));


    if (choice === 1) {

        amount = Number(prompt("Enter amount to deposit: "));

        if (amount > 0) {

            balance = balance + amount;

            console.log("Deposit successful!");
            console.log("Your new balance is: " + balance);

        } else {

            console.log("Invalid deposit amount!");

        }

    }

    else if (choice === 2) {

        amount = Number(prompt("Enter amount to withdraw: "));

        if (amount > 0 && amount <= balance) {

            balance = balance - amount;

            console.log("Withdrawal successful!");
            console.log("Your new balance is: " + balance);

        } else {

            console.log("Invalid amount or insufficient balance!");

        }

    }

    else if (choice === 3) {

        console.log("Your current balance is: " + balance);

    }

    else if (choice === 4) {

        console.log("Thank you for using our ATM.");
        console.log("Goodbye!");

    }

    else {

        console.log("Invalid option. Please select between 1 and 4.");

    }

}

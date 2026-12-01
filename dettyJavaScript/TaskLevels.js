// if even number, find the factors then sum.


const prompt = require('prompt-sync')();

      let number = Number(prompt("Enter an even number"));

 let sum = 0;

 if(number%2 == 0){

for (let count = 1; count <= number; count++){
        
        if (number % count == 0) {
        
sum = sum + count;

    }

  }

}

console.log("sum of factors", sum);





const prompt = require("prompt -sync")();



const prompt = require('prompt-sync')();

const number = Number(prompt("enter your number "));

if (number % 2 === 0) {
  console.log(`${number} is even!`);
} else {
  console.log(`${number} is odd!`);
}





console.log(`${number} is odd`);





console.log('${number}



console.log(`${number} is an even number`);

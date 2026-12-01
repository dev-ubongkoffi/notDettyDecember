function fizzBuzz(number) {

    if (number % 3 === 0 && number % 5 === 0) {
        return "FizzBuzz";
    }

    if (number % 3 === 0) {
        return "Fizz";
    }

    if (number % 5 === 0) {
        return "Buzz";
    }
    
    else {

    return String(number);
    
    }

}


console.log(fizzBuzz(45));
console.log(fizzBuzz(105));
console.log(fizzBuzz(2));

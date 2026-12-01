let num1 = 7;
let num2 = 3;
let num3 = 9;

// Calculate sum
let sum = num1 + num2 + num3;

// Calculate average
let average = sum / 3;

// Calculate product
let product = num1 * num2 * num3;

// Find smallest number
let smallest = num1;

if (num2 < smallest) {
    smallest = num2;
}

if (num3 < smallest) {
    smallest = num3;
}

// Find largest number
let largest = num1;

if (num2 > largest) {
    largest = num2;
}

if (num3 > largest) {
    largest = num3;
}

// Display results
console.log("Sum:", sum);
console.log("Average:", Math.floor(average));
console.log("Product:", product);
console.log("Smallest:", smallest);
console.log("Largest:", largest);

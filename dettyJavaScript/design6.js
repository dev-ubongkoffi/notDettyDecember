let num1 = 15;
let num2 = 8;
let num3 = 25;
let num4 = 4;
let num5 = 12;

let largest = num1;
let smallest = num1;

// Find largest
if (num2 > largest) {
    largest = num2;
}

if (num3 > largest) {
    largest = num3;
}

if (num4 > largest) {
    largest = num4;
}

if (num5 > largest) {
    largest = num5;
}

// Find smallest
if (num2 < smallest) {
    smallest = num2;
}

if (num3 < smallest) {
    smallest = num3;
}

if (num4 < smallest) {
    smallest = num4;
}

if (num5 < smallest) {
    smallest = num5;
}

console.log("Largest:", largest);
console.log("Smallest:", smallest);

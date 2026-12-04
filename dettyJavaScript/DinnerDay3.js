let sentence = "";

let words = sentence.split(" ");

let count = 0;

for (let counter = 0; counter < words.length; counter++) {

    if (words[counter].length > 5) {

        count++;

    }

}

console.log(count);

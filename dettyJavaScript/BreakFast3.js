

//input = "I love Programming"

// output = ["I" "Love" "Programming"]


function ArrayWords(sentence) {

    let words = sentence.split(" ");

    return words;

}

let result = ArrayWords("I love Programming");

console.log(result);

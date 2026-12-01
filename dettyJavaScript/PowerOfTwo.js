function isPowerOfTwo(number) {

    if (number < 1) {
        return false;
    }

    let isTrue = false;

    for (let power = 0; power <= number; power++) {

        let result = 2 ** power;

        if (result === number) {
            isTrue = true;
           
        }
    }

    return isTrue;
}

console.log(isPowerOfTwo(16)); 
console.log(isPowerOfTwo(40)); 


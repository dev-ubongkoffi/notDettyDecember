function InLove(flower1, flower2) {

    if (flower1 % 2 == 0 && flower2 % 2 != 0) {
        return true;
    } else if (flower1 % 2 != 0 && flower2 % 2 == 0) {
        return true;
    } else {
        return false;
    }
}

console.log(InLove(4, 7));
console.log(InLove(2, 6));
console.log(InLove(3, 5));

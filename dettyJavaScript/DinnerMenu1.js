
function  ridersPay(deliveries) {

    let amount;

    if (deliveries >= 70) {
        amount = 500;
    } else if (deliveries >= 60) {
        amount = 250;
    } else if (deliveries >= 50) {
        amount = 200;
    } else {
        amount = 160;
    }

    return (deliveries * amount) + 5000;
}

console.log(ridersPay(80));
console.log(ridersPay(25));


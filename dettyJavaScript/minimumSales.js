let sales = 0;
let income = 0;

while (income < 30000) {
    sales = sales + 100;

    if (sales <= 5000) {
        income = 5000 + (sales * 0.06);
    }
    else if (sales <= 10000) {
        income = 5000 + (5000 * 0.06) + ((sales - 5000) * 0.08);
    }
    else {
        income = 5000 + (5000 * 0.06) + (5000 * 0.08) + ((sales - 10000) * 0.10);
    }
}

console.log("Minimum sales needed: $" + sales);
console.log("Annual income: $" + income);

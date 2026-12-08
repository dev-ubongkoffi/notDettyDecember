firstNumber = 0
secondNumber = 1

print(firstNumber, secondNumber, end=" ")

for count in range(101):

    thirdNumber = firstNumber + secondNumber

    if thirdNumber > 100:
        break

    print(thirdNumber, end=" ")

    firstNumber = secondNumber
    secondNumber = thirdNumber

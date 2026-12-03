
secretNumber = 20

for count in range(1, 1001):

    guess = int(input("Guess the secret number: "))

    if guess == secretNumber:

        print("Congratulations! Your guess is correct.")
        break

    elif guess >= 10 and guess < 20:

        print("Your guess is close! But too low")

    elif guess > 20 and guess <= 40:

        print("Your guess is close! But too high")

    else:

        print("You are far away from the answer, try again")

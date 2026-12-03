balance = 1000
choice = 0
amount = 0

while choice != 4:

    print("chose option 1. Deposit")
    print("chose option 2. Withdraw")
    print("chose option 3. Check Balance")
    print("chose option 4. Exit")

    choice = int(input("Chose an option: "))


    if choice == 1:

        amount = int(input("Enter amount to deposit: "))

        if amount > 0:

            balance = balance + amount

            print("Deposit successful!")
            print("Your new balance is:", balance)

        else:

            print("Invalid deposit amount!")


    elif choice == 2:

        amount = int(input("Enter amount to withdraw: "))

        if amount > 0 and amount <= balance:

            balance = balance - amount

            print("Withdrawal successful!")
            print("Your new balance is:", balance)

        else:

            print("Invalid amount or insufficient balance!")


    elif choice == 3:

        print("Your current balance is:", balance)


    elif choice == 4:

        print("Thank you for using our ATM.")
        print("Goodbye!")


    else:

        print("Invalid option. Please select between 1 and 4.")

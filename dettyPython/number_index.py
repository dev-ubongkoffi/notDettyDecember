numbers = [5, 10, 25, 40, 55, 60]

target = 40

index = -1

for count in range(len(numbers)):

    if numbers[count] == target:

        index = count

        break

print("The number is at index:", index)

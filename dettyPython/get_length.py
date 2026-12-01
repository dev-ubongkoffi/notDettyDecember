def get_length(word):
    count = 0

    for letter in word:
        count = count + 1

    return count


word = input("Enter a word: ")

print(get_length(word))

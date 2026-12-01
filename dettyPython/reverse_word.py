def reverse_word(word):
    reverse = ""

    for letter in word:
        reverse = letter + reverse

    return reverse


word = input("Enter a word: ")

print(reverse_word(word))

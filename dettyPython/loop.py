#write  a program that uses a loop to process a string entered by the user and display each word on a seperate line.





word =input("enter a word")
for letter in word:
   print(letter.upper())
   
   
   
   
   
  def count_vowels(word):

    count = 0
    vowels_words = ""

    for letter in word:

        if letter in "aeiouAEIOU" and letter not in vowels_words:

            count += 1

            vowels_words += letter

    return count


result = count_vowels("Pineapple")

print(result)

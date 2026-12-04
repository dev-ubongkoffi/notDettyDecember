sentence = ""

words = sentence.split(" ")

count = 0

for counter in range(len(words)):

    if len(words[counter]) > 5:

        count += 1

print(count)

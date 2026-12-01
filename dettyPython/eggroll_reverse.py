#input  - eggroll
#output - llorgge



def reverse_word(word):
    reversed_word = " "
    
    for letter in word:
        reversed_word = letter + reversed_word
    
    
    return reversed_word
    
result = reverse_word("eggroll")
print (result)

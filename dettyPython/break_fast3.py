# write a function that takes a collection of numbers and returns an equivalent collection that contains True for all position where there are even numbers  and False  in all position where there are odd numbers.


def number_collection(numbers):

    equivalent_collection = []

    #numbers = int(input("enter the numbers"))
      
    for count in range(len(numbers)):
        
        if (numbers[count] %2 ==0):
        
            equivalent_collection.append(True)
            
            
        else:
            
            equivalent_collection.append(False)
              
    return equivalent_collection
            
        
numbers = [1, 2, 3, 4, 5, 6, 7, 8, 9]

print(number_collection(numbers))






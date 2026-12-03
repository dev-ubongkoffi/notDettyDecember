def in_love(flower1, flower2):

    if flower1 % 2 == 0 and flower2 % 2 != 0:
        return True

    elif flower1 % 2 != 0 and flower2 % 2 == 0:
        return True

    else:
        return False


print(in_love(10, 7))
print(in_love(8, 12))
print(in_love(7, 9))

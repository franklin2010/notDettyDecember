def print_fibonacci(): 
    first = 0 
    second = 1 
    while first <= 100:
        print(first) 
        next_number = first + second 
        first = second 
        second = next_number
print_fibonacci()

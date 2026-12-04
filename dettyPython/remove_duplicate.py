def remove_duplicate_in_array(numbers):
    result = [] 
    for n in numbers: 
        if n not in result: 
            result.append(n)    
    return result 
print(remove_duplicate_in_array([1, 2, 2, 3, 1]))

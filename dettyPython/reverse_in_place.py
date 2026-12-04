def reverse_in_place(numbers): 
    left = 0 
    right = len(numbers) - 1 
    while left < right: 
        temp = numbers[left] 
        numbers[left] = numbers[right]
        numbers[right] = temp 
        left = left + 1 
        right = right - 1 

numbers = [1, 2, 3, 4, 5] 
reverse_in_place(numbers) 
print(numbers)

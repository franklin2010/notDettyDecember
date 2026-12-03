def second_largest(numbers):
    largest = max(numbers)
    second = None
    for n in numbers:
        if n < largest: 
            if second is None or n > second:
                second = n
    return second
def count_negatives(numbers):
    count = 0
    for n in numbers:
        if n < 0:
            count = count + 1
    return count
print(second_largest([10, 20, 4, 45, 99])) 
print(second_largest([2.5, 9.1, 7.3]))
print(count_negatives([3, -1, -5, 0, 7, -2]))

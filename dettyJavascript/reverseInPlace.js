function reverseInPlace(numbers) { 
let left = 0; 
let right = numbers.length - 1;  
while (left < right) { 
const temp = numbers[left];    
numbers[left] = numbers[right]; 
numbers[right] = temp;
left = left + 1;  
right = right - 1;
} 
}
const numbers = [1, 2, 3, 4, 5];
reverseInPlace(numbers);
console.log(numbers);

function printFibonacci() {
let first = 0; 
let second = 1;
while (first <= 100) { 
console.log(first); 
const nextNumber = first + second; 
first = second;
second = nextNumber;
} 
}
printFibonacci();


const readline = require("readline/promises");
const rl = readline.createInterface({ input: process.stdin, output: 
process.stdout }); 
function isPrime(n) { 
if (n < 2) {
return false;
} 
for (let i = 2; i < n; i++) { 
if (n % i === 0) { 
return false; 
}
} 
return true;
}
async function main() {
const number = Number(await rl.question("Enter a number: "));
if (isPrime(number)) {
console.log(number + " is a prime number"); Page 5 of 12 
} else { 
console.log(number + " is not a prime number"); 
}
console.log("Prime numbers between 1 and " + number);  
for (let n = 1; n <= number; n++) {
if (isPrime(n)) {
console.log(n);
} 
} 
rl.close(); 
} 
main();

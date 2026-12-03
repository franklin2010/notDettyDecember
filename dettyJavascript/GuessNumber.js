const readline = require("readline/promises");
const rl = readline.createInterface({ input: process.stdin, output: 
process.stdout }); 
async function main() { 
const secret = 7;
let guess = Number(await rl.question("Guess the number: ")); 
while (guess !== secret) { 
if (guess > secret) {   
console.log("Too high"); 
} else {     
console.log("Too low"); 
}   
guess = Number(await rl.question("Try again: ")); 
} 
console.log("Correct! You got it");  
rl.close();
}
main();

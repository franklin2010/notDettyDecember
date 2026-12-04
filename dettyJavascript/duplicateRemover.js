function removeDuplicateInArray(numbers) { 
const result = [];
for (let i = 0; i < numbers.length; i++) {
if (!result.includes(numbers[i])) {
result.push(numbers[i]);
} 
} 
return result;
} 
module.exports = removeDuplicateInArray;
if (require.main === module) {
console.log(removeDuplicateInArray([1, 2, 2, 3, 1]));
}

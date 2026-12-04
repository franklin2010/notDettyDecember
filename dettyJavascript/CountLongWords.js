function countLongWords(sentence) { 
    const words = sentence.split(" "); 
    let count = 0; 
    for (let i = 0; i < words.length; i++) { 
        let letters = 0; 
        for (let j = 0; j < words[i].length; j++) {
            if (/[a-zA-Z]/.test(words[i][j])) {
                letters = letters + 1;
            }
        } 
        if (letters > 5) {
            count = count + 1;
        }
    }
        return count;
}
console.log(countLongWords("The quick brown fox jumped over the lazy sleeping dog")); 
console.log(countLongWords("Hello, wonderful world!"));

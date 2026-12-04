def count_long_words(sentence):
    count = 0 
    for word in sentence.split(): 
        letters = 0 
        for ch in word: 
            if ch.isalpha(): 
                letters = letters + 1
    if letters > 5: 
        count = count + 1 
    return count
print(count_long_words("The quick brown fox jumped over the lazy sleeping dog")) 
print(count_long_words("Hello, wonderful world!"))

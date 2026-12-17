from typing import Dict # this adds type hinting for Dict

def count_characters(word: str) -> Dict[str, int]:
    res ={}
    for i in range(len(word)):
        c = word[i]
        if c in res:
            res[c]=res[c]+1
        else: 
              res[c]=1  
    return res;




# don't modify below this line
print(count_characters("hello"))
print(count_characters("world"))
print(count_characters("hello world"))
print(count_characters("this is a longer sentence"))

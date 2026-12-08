def concatenate(s1: str, s2: str) -> str:
    str = s1+s2
    if(len(str)>10):
        return "Too long!"
    else:
        return str      




# do not modify below this line
print(concatenate("He", "llo"))
print(concatenate("Hello ", "world!"))
print(concatenate("Length", "of10"))

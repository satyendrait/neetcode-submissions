class TextProcessor:
    # Implement method overloading for format_text method
    def format_text(self,txt1:str, txt2:str=0)->str:
        if txt2:
            return txt1+txt2
        else: 
            return txt1.upper()    



# Don't modify the code below
processor = TextProcessor()
print(processor.format_text("hello"))
print(processor.format_text("hello", "world"))

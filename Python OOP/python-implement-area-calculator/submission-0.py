import math

class AreaCalc:
    # TODO: Implement calculate method
    def calculate(self, length:int, width=None)->int:
        if width:
            return round(length*width,2);
        else:
            return round(math.pi*length*length,2);    
    

    
# Don't modify the following code
calc = AreaCalc()
print(calc.calculate(5))    
print(calc.calculate(4, 6))

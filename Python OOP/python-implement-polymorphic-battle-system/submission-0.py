class Hero:
    def __init__(self, name: str, power: int):
        self.name = name
        self.health = 100
        self.power = power
    
    def attack(self) -> int:
        return self.power

# TODO: Implement the Warrior and Mage classes
class Warrior(Hero):
    def attack(self)->int:
        return self.power+10
# TODO: Implement the battle function
class Mage(Hero):
     def __init__(self, name: str, power: int):
        self.name = name
        self.health = 80
        self.power = power
     def attack(self)->int:
        return self.power+20
def show_attack(hero:Hero)->None:
    print("{} attacks with {} damage!".format(hero.name,hero.attack()))
# Do not modify the following code
warrior = Warrior("Bob", 20)
mage = Mage("Alice", 15)

show_attack(warrior)  
show_attack(mage)    

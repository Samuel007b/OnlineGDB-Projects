animal0={"nome": "bob", "idade": 3}
print(animal0)

def entraAnimal():
    animal={}
    animal['nome'] = input("Nome: ")
    animal['idade'] = int(input("Idade: "))
    return(animal)
novo = entraAnimal()
print(novo)
# Orientações iniciais: fiz este programa de duas formas diferentes, apenas utilizando códigos diferentes mas com o mesmo propósito.

####################################################################

print("----- Média Global -----") # Texto inicial (título) opcional
disciplinas = 0 # disciplinas equivale a quantidade de disciplinas que o usuário deseja inserir as notas, sendo que, neste caso, devemos definir disciplinas=0 pois utilizaremos esta variável futuramente para a próxima repetição (linha seguinte)
while disciplinas<2: # caso o usuário definir a quantidade de disciplinas menor que 2, a string (texto) abaixo irá se repetir, até que o usuário defina disciplinas como um número aceiável (maior que 2, nesse caso)
    disciplinas = int(input("Número de disciplinas: ")) # pedimos ao usuário que insira quantas notas de disciplinas ele deseja calcular, lembrando que essa string (texto) irá se repetir dependendo do valor que o usuário definir para disciplinas
print("\nEntrada das notas:") # String (texto) opcional, que se refere ao início do processo em que o usuário irá inserrir as notas
soma = 0 # soma equivale a soma final de todas as notas das disciplinas, em que definimos soma igual a 0, pois utilizaremos esta variável futuramente no final de uma repetição
for d in range(1, disciplinas+1): # sugiro vcs relerem os textos da Aula 6, páginas 38 a 46 para entenderem a lógica do "for" em C
# Em Python o "for" é utilizado da forma acima, em que...
    nota = -1
    while nota<0 or nota>100:
        nota = float(input(f"{d}ª disciplina: [0, 100]: "))
    soma+=nota
print(f"Média Global igual a {soma/disciplinas:.2f}.\n")

####################################################################

print("\n----- Média Global -----")
disciplinas = 0
while True:
        disciplinas = int(input("Número de disciplinas: "))
        if disciplinas>1:
            break
print("\nEntrada das notas:")
soma = 0
for d in range(1, disciplinas+1):
    while True:
        nota = float(input(f"{d}ª disciplina: [0, 100]: "))
        if 0<=nota<=100:
            break
    soma+=nota
print(f"Média Global igual a {soma/disciplinas:.2f}.")
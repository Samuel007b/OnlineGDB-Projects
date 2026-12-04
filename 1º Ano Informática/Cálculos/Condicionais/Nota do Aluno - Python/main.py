nota = float(input("Nota: "))
if nota>=60:
    print("Aprovado!")
else:
    print("Reprovado!")
    print("Faltou", 60-nota, "pontos")
peso = float(input("Informe o seu peso (kg): "))
altura = float(input("Informe a sua altura (m): "))
imc = peso / altura**2
print(f"\nSeu IMC é igual a {imc:g}.")
if imc>=40:
    print("Você está com obesidade grau III!")
elif imc>=35:
    print("Você está com obesidade grau II!")
elif imc>=30:
    print("Você está com obesidade grau I!")
elif imc>=25:
    print("Você está com sobrepeso!")
elif imc>=18.5:
    print("Você está com o peso ideal!")
else:
    print("Você está abaixo do peso ideal!")
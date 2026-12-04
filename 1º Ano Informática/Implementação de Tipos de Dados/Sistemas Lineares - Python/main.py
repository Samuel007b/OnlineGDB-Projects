print("------ Resolvendo sistemas lineares ------\n")
print("|ax + by = c")
print("|dx + ey = f\n")
print("Entrada dos coeficientes")
si = {}
for coef in "abcdef":
    while True:
        si[coef] = float(input(f"Digite o coeficiente {coef}: "))
        if coef!='c' and coef!='f' and si[coef]==0:
            print(f"O coeficiente {coef} não pode ser zero!")
        else:
            break
divisor = si['a']*si['e']-si['b']*si['d']
if divisor ==0:
    print("\nNão há solução!\n")
else:
    y = (si['a']*si['f']-si['c']*si['d'])/divisor
    x = (si['c']-si['b']*y)/si['a']
    print(f"\n|{si['a']:.1f}x{si['b']:.1f}y={si['c']:.1f}")
    print(f"|{si['d']:.1f}x{si['e']:.1f}y={si['f']:.1f}")
    print(f"\nResolução: x = {x:.2f} e y = {y:.2f}.")
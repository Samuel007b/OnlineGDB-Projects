psi = float(input("Pressão em libras por polegada quadrada: "))
atm = psi / 14.7
pa = atm * 101325
print(f"{psi:g} psi = {atm:g} atm = {pa} Pa")
print("%g psi = %g atm" % (psi, atm))
print("%g psi = %g Pa" % (psi, pa))
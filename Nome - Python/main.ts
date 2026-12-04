var name = 'Samuel Miranda de Carvalho'
let nome = ""
let i = 0, j = 0

for (const letter of name) {
    if (name[i] !== ' ') {
        nome += name[i]
    } else {
        j += 1
        if (j === 1) {
            nome += name[i]
        } else {
            break
        }
    }
    i += 1
}

console.log(nome)
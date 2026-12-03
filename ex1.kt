val palavra = "Universidade"

for (letra in palavra) {

    if (letra.lowercase() in "aeiou") {
        continue
    }

    println(letra)
}
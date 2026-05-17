fun main() {
    val titleArray = arrayOf("Jumangi", "Toy Story", "Pulp fiction", "Batman el caballero de la noche", "Kill Bill")

    var maxLenght = 0
    var longestTitle = ""
    for (title in titleArray) {
        val titleLenght = title.length
        if (titleLenght > maxLenght) {
            maxLenght = titleLenght
            longestTitle = title
        }
    }

    println(longestTitle)
}

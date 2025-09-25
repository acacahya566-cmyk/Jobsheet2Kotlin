fun main(args: Array<String>) {
    var maybeNumber: Int? = 15
    maybeNumber = null
    // Jika ingin menghindari error, gunakan ?. atau !!.
    println(maybeNumber?.times(2) ?: "maybeNumber is null")

    var s1 = "Hello"
    var s2: String? = "World"

    println(s1.length) // aman, s1 bukan nullable
    println(s2?.length ?: "s2 is null") // aman, gunakan ?. dan ?:
}
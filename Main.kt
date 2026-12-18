const val VERSION = "1.0.0"
const val NAME = "lang-kotlin"

fun fib(n: Int): List<Long> {
    val count = n.coerceIn(0, 50)
    val out = ArrayList<Long>(count)
    var a = 0L
    var b = 1L
    repeat(count) {
        out.add(a)
        val next = a + b
        a = b
        b = next
    }
    return out
}

fun primes(rawLimit: Int): List<Int> {
    val limit = rawLimit.coerceIn(2, 200)
    val sieve = BooleanArray(limit + 1) { true }
    sieve[0] = false
    sieve[1] = false
    var p = 2
    while (p * p <= limit) {
        if (sieve[p]) {
            var m = p * p
            while (m <= limit) {
                sieve[m] = false
                m += p
            }
        }
        p++
    }
    return (2..limit).filter { sieve[it] }
}

fun parseIntOr(value: String, fallback: Int): Int = value.toIntOrNull() ?: fallback

fun usage(): String = listOf(
    "Sunset Polyglot - Kotlin CLI v" + VERSION,
    "Usage: java -jar sunset.jar <command> [arg]",
    "Commands:",
    "  hello [name]    Greet someone",
    "  fib [n]         First n Fibonacci numbers (default 10)",
    "  primes [limit]  Primes up to limit (default 30)",
    "  version         Show CLI version"
).joinToString("\n")

fun main(args: Array<String>) {
    val cmd = args.getOrNull(0) ?: "help"
    val arg = args.getOrNull(1) ?: ""

    when (cmd) {
        "hello" -> println("Hello, " + (arg.ifEmpty { "world" }) + "! Welcome to Kotlin x Sunset Polyglot.")
        "fib" -> println(fib(parseIntOr(arg, 10)).joinToString(" "))
        "primes" -> println(primes(parseIntOr(arg, 30)).joinToString(" "))
        "version" -> println("$NAME v$VERSION - sunsetcomp")
        else -> println(usage())
    }
}

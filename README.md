<div align="center">

<img src="banner.png" width="100%" alt="Kotlin — Sunset Polyglot banner" />

<br/><br/>

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![CLI tool](https://img.shields.io/badge/CLI-tiny%20tool-22c55e?style=for-the-badge&logo=gnometerminal&logoColor=white)
![No dependencies](https://img.shields.io/badge/dependencies-0-0ea5e9?style=for-the-badge)
![License MIT](https://img.shields.io/badge/license-MIT-facc15?style=for-the-badge)

**Concise, modern, multiplatform JVM power**

[🌐 Showcase website](https://sunsetcomp.github.io/showcase/) · [👤 sunsetcomp](https://github.com/sunsetcomp) · [⭐ LarpX Next](https://github.com/sunsetcomp/LarpX) · [💜 Fluxer](https://fluxer.gg/lwgea7Sl)

</div>

---

## Kotlin · Sunset Polyglot

A tiny zero-dependency **Kotlin** CLI from the **Sunset Polyglot Showcase** — 12 languages, one consistent toolkit. It greets you, prints Fibonacci numbers and finds primes, all in a few readable lines of idiomatic Kotlin.

### What it does

| Command | Output | Example |
| --- | --- | --- |
| `hello [name]` | Friendly greeting | `hello Sunset` |
| `fib [n]` | First `n` Fibonacci numbers (default 10, max 50) | `fib 10` |
| `primes [limit]` | Primes up to `limit` (default 30, max 200) | `primes 30` |
| `version` | CLI name and version | `version` |
| `help` | Usage summary | `help` |

### Quick start

Requires **Kotlin 1.9+** and a **JDK 17+**.

```bash
kotlinc Main.kt -include-runtime -d sunset.jar && java -jar sunset.jar hello Sunset
kotlinc Main.kt -include-runtime -d sunset.jar && java -jar sunset.jar fib 10
kotlinc Main.kt -include-runtime -d sunset.jar && java -jar sunset.jar primes 30
```

### Sample output

```text
$ kotlinc Main.kt -include-runtime -d sunset.jar && java -jar sunset.jar hello Sunset
Hello, Sunset! Welcome to Kotlin x Sunset Polyglot.
$ kotlinc Main.kt -include-runtime -d sunset.jar && java -jar sunset.jar fib 10
0 1 1 2 3 5 8 13 21 34
$ kotlinc Main.kt -include-runtime -d sunset.jar && java -jar sunset.jar primes 30
2 3 5 7 11 13 17 19 23 29
$ kotlinc Main.kt -include-runtime -d sunset.jar && java -jar sunset.jar version
lang-kotlin v1.0.0 - sunsetcomp
```

### Project structure

```text
lang-kotlin/
├── Main.kt
├── banner.png
├── LICENSE
└── README.md
```

### Code

The whole program lives in [`Main.kt`](./Main.kt) — standard library only, no generated code, no hidden dependencies.

---

<div align="center">

### Sunset Polyglot Showcase

**12 languages · one style · tiny useful tools**

[Python](https://github.com/sunsetcomp/lang-python) · [Go](https://github.com/sunsetcomp/lang-go) · [C++](https://github.com/sunsetcomp/lang-cpp) · [Rust](https://github.com/sunsetcomp/lang-rust) · [JavaScript](https://github.com/sunsetcomp/lang-javascript) · [Swift](https://github.com/sunsetcomp/lang-swift) · [Java](https://github.com/sunsetcomp/lang-java) · [Kotlin](https://github.com/sunsetcomp/lang-kotlin) · [PHP](https://github.com/sunsetcomp/lang-php) · [TypeScript](https://github.com/sunsetcomp/lang-typescript) · [Lua](https://github.com/sunsetcomp/lang-lua) · [Zig](https://github.com/sunsetcomp/lang-zig)

[Open the showcase website](https://sunsetcomp.github.io/showcase/) · [All repositories](https://github.com/sunsetcomp?tab=repositories)

<sub>Built by <a href="https://github.com/sunsetcomp">sunsetcomp</a> · MIT License · 2026</sub>

</div>

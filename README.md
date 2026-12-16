# E++ to Jasmin compiler

A compiler for **E++**, a small Spanish-keyword language, that produces **Jasmin** assembly and runs
on the **JVM**. Built with **ANTLR 4** and Java as the final project of the *Compiladores* course
(Computer Engineering, Universidad de Alcalá, 2025/26). The course grade was **Matrícula de Honor**,
the highest distinction.

The repository holds the three parts of the project:

| Part | Folder | What it does |
|---|---|---|
| 1 | [`csv/`](csv) | CSV validator that turns valid files into JSON-style records and reports semantic errors with their exact position |
| 2 | [`jasmin/`](jasmin) | Hand-written Jasmin programs (loops, nested ifs, functions with parameters, string concatenation…) used to learn the JVM before generating code |
| 3 | [`epp/`](epp) | The E++ compiler: lexer, parser, type checking, scopes and Jasmin code generation |

The full report (82 pages, in Spanish) is in [`doc/Compiladores_PL3.pdf`](doc/Compiladores_PL3.pdf).

## E++ in one example

```text
# Sum of the first n numbers, with an int -> float promotion
asignar n = 5;P
asignar total = 0;P

para (asignar i = 1, i < n + 1, i = i + 1) ->
    total = total + i;P
terminar

asignar media = total / 2.5;P
mostrar "total = " + total;P
mostrar media;P

total > 10 ??? si ->
    asignar total = "shadowed";P
    mostrar total;P
terminar
no ->
    mostrar "small";P
terminar
```

```text
$ make run-epp FILE=sample.epp
total = 15
6.0
shadowed
```

Errors are reported with their position, and no code is generated:

```text
[Semantic Error] Symbol redeclaration
  ├─ Location : line 2, column 0
  └─ Details  : The symbol 'x' is already declared in the current scope

[Semantic Error] Undefined symbol
  ├─ Location : line 3, column 0
  └─ Details  : The symbol 'y' is not declared
```

### The language

- **Types:** `int`, `float`, `bool` (`verdadero` / `falso`) and `string`, all inferred from the value.
- **Statements** end in `;P`; **blocks** open with `->` and close with `terminar`; comments start with `#`.
- `asignar x = …;P` declares a variable, `x = …;P` assigns to it, `mostrar …;P` prints.
- `cond ??? si -> … terminar no -> … terminar` (if/else), `cond ??? mientras -> … terminar` (while),
  `para (asignar i = 0, i < n, i = i + 1) -> … terminar` (for).
- Arithmetic `+ - * /` with precedence and parentheses, comparisons `> < == !=`, and `+` on strings.
- Float literals cannot end in zero: `2.5` and `2.` are valid, `2.0` is not.

## How it works

```text
source.epp ─► eppLexer.g4 ─► eppParser.g4 ─► parse tree ─► SemanticVisitor ─► Name.j ─► jasmin.jar ─► Name.class ─► JVM
                                                                │
                                                          SymbolTable
```

- **Grammars** ([`eppLexer.g4`](epp/src/eppLexer.g4), [`eppParser.g4`](epp/src/eppParser.g4)): separate
  lexer and parser grammars, with labelled alternatives for operator precedence.
- **[`SemanticVisitor`](epp/src/SemanticVisitor.java)** walks the tree once. It checks types and emits
  Jasmin at the same time:
  - type checking for operations, assignments and literals, with `int → float` promotion (`i2f`);
  - string concatenation through `java/lang/StringBuilder`, picking the right `append` descriptor
    for each operand type;
  - typed instructions (`istore`/`fstore`/`astore`, `iadd`/`fadd`…) and labels for `if`, `while` and `for`.
- **[`SymbolTable`](epp/src/SymbolTable.java)** keeps a stack of scopes. Each block and each `for`
  opens a scope, so inner variables can shadow outer ones and disappear when the block ends.
- **Local slots are reused:** when a scope closes, its JVM local slots are freed for the next block.
  `.limit locals` is the maximum in use at once, not the number of variables
  ([`test_slot_reuse.epp`](epp/files/test_slot_reuse.epp) declares 10 variables and uses 5 slots).
- **Typed errors:** `UndefinedSymbolError`, `SymbolRedeclarationError`, `IncompatibleTypesError`,
  `OperationTypeError` and `LiteralTypeError`. All errors are collected before deciding whether to
  generate code.

The CSV part follows the same design: a grammar ([`csv.g4`](csv/src/csv.g4)) that accepts `,`, `;`
and `|` as separators, and a visitor that detects empty files, empty or duplicated header columns,
and rows with the wrong number of fields.

## Build and run

Requires **JDK 21+**. ANTLR 4.13.2 and Jasmin are included in [`lib/`](lib), and the parsers are
generated during the build.

**Linux / macOS (Makefile)**

```bash
make                                                    # build both compilers into build/
make run-epp FILE=epp/files/bucles_y_condicionales.epp  # E++ -> Jasmin -> .class -> run
make run-csv FILE=csv/files/comma_csv.csv               # CSV -> JSON-style output
make run-jasmin FILE=jasmin/IfsAnidados.j               # assemble and run a hand-written program
make clean
```

The generated `.j` file is kept in `build/out/` so you can read the assembly. The class name comes
from the file name; pass `NAME=…` if the file name is not a valid Java identifier.

**Windows (PowerShell)**

```powershell
.\build.ps1 -Modulo epp -GenerateAntlr $true -LexerParserSeparated $true   # needs the antlr4 command
.\run_compiler.ps1 -build $false -modulo epp -mainClass Main -fileName bucles_y_condicionales.epp -destName bucles_y_condicionales.j
.\jasmin_run.ps1 -file bucles_y_condicionales.j -jasminDir epp\files\jasmin
```

## Examples

[`epp/files/`](epp/files) contains the test programs:

| Program | Expected result |
|---|---|
| `bucles_y_condicionales.epp`, `declaraciones.epp`, `test_shadowing.epp`, `test_slot_reuse.epp`, `test_string_concat.epp`, `test_type_coercion.epp` | Compile and run |
| `fallos_declaraciones.epp`, `test_scope_simple.epp`, `test_for_scope.epp` | Semantic errors on purpose (redeclarations, variables used outside their scope) |
| `*.e++` | Syntax samples from an earlier stage of the course: they use undeclared variables, so they stop at the semantic check |

[`epp/files/jasmin/`](epp/files/jasmin) holds some of the generated Jasmin files, for reference.

## Known limitations

- **Functions** (`asignar f(a, b) -> … devolver …; terminar`) are parsed, but code generation for
  them is not implemented. The hand-written Jasmin in part 2 shows the target code.
- **Hexadecimal literals** are recognised by the lexer but not accepted by the parser.
- After a **syntax error**, ANTLR reports it, but the semantic pass can then stop with a
  `NullPointerException` instead of a clean message.
- An **empty program** generates `.limit locals 0`, which the JVM rejects.
- The `for` update must be an assignment (`i = i + 1`). `para.epp` and `E++.txt` use the older
  `i + 1` form and do not parse.
- `test_scopes.epp` has a syntax error (`si 1 == 1`) and an infinite `while` loop.

## License

[MIT](LICENSE). The jars in [`lib/`](lib) are third-party software under their own licenses:
ANTLR 4 (BSD-3-Clause) and Jasmin 2.4.

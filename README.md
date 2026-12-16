# ⚙️ E++ to Jasmin Compiler

![Java](https://img.shields.io/badge/Java-21+-ED8B00?style=flat&logo=openjdk&logoColor=white)
![ANTLR](https://img.shields.io/badge/ANTLR-4.13.2-E34F26?style=flat)
![Jasmin](https://img.shields.io/badge/Jasmin-2.4-6B7280?style=flat)
![JVM](https://img.shields.io/badge/Target-JVM%20bytecode-007396?style=flat)
![License](https://img.shields.io/badge/License-MIT-22c55e?style=flat)

A compiler for **E++**, a small language with Spanish keywords, built with **ANTLR 4** and **Java**. It parses the source,
type-checks it, generates **Jasmin** assembly and turns it into JVM bytecode that runs on any Java runtime. Final project of the
*Compiladores* course (Computer Engineering, Universidad de Alcalá, 2025/26), graded with **Matrícula de Honor**, the highest
distinction.

The repository is built in three stages: a CSV validator to learn semantic analysis, hand-written Jasmin programs to learn the
target machine, and finally the full E++ compiler.

---

## 🎬 Showcase

<table width="100%">
  <tr>
    <th width="50%">E++ source</th>
    <th width="50%">Compiled and run on the JVM</th>
  </tr>
  <tr>
    <td>

```text
# Sum of the first n numbers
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

</td>
    <td>

```text
$ make run-epp FILE=sample.epp
total = 15
6.0
shadowed
```

`total / 2.5` promotes `int` to `float` (`i2f`), `"total = " + total` becomes a `StringBuilder` chain, and the `total`
inside the `if` is a new variable that shadows the outer one.

</td>
  </tr>
  <tr>
    <th>Program with errors</th>
    <th>Compiler output (no code is generated)</th>
  </tr>
  <tr>
    <td>

```text
asignar x = 1;P
asignar x = "again";P
y = x + 2;P
```

</td>
    <td>

```text
[Semantic Error] Symbol redeclaration
  ├─ Location : line 2, column 0
  └─ Details  : The symbol 'x' is already declared in the current scope

[Semantic Error] Undefined symbol
  ├─ Location : line 3, column 0
  └─ Details  : The symbol 'y' is not declared
```

</td>
  </tr>
</table>

---

## 📦 Tech Stack

| Tool | Purpose |
|---|---|
| [Java 21](https://openjdk.org/) | Compiler implementation: records, sealed interfaces and pattern-matching `switch` |
| [ANTLR 4.13.2](https://www.antlr.org/) | Lexer and parser generation from the `.g4` grammars, visitor pattern over the parse tree |
| [Jasmin 2.4](https://jasmin.sourceforge.net/) | Assembler that turns the generated `.j` files into `.class` files |
| [GNU Make](https://www.gnu.org/software/make/) / PowerShell | Build and run scripts for Linux/macOS and Windows |
| [LaTeX](https://www.latex-project.org/) | Project report |

---

## 🔁 How It Works

```text
source.epp ─► eppLexer.g4 ─► eppParser.g4 ─► parse tree ─► SemanticVisitor ─► Name.j ─► jasmin.jar ─► Name.class ─► JVM
                                                                  │
                                                            SymbolTable
```

- **Grammars:** separate lexer and parser grammars, with labelled alternatives that encode operator precedence.
- **One pass:** `SemanticVisitor` walks the tree once, checking types and emitting Jasmin at the same time.
- **Scopes:** `SymbolTable` keeps a stack of scopes. Every block and every `for` opens one, so inner variables can shadow
  outer ones and disappear when the block ends.
- **Local slot reuse:** when a scope closes, its JVM local slots are freed for the next block, and `.limit locals` is the
  maximum in use at once. [`test_slot_reuse.epp`](epp/files/test_slot_reuse.epp) declares 10 variables and uses 5 slots.
- **Typed errors:** every error is a `record` that implements a `sealed interface`, and the formatter uses an exhaustive
  pattern-matching `switch`. All errors are collected before deciding whether to generate code.

---

## 🗂️ Project Parts

### `1` — CSV to JSON Validator

> Parse CSV files with `,`, `;` or `|` as separators, report semantic errors with their exact position, and convert
> valid files into JSON-style records.

| File | Description |
|---|---|
| `csv.g4` | Grammar for header, rows, quoted and unquoted fields, and the three separators |
| `MyCsvVisitor.java` | Visitor that checks the header and every row and builds the JSON-style output |
| `CsvSemanticError.java` | Sealed interface for the four error types: `EmptyFileError`, `EmptyHeaderColumnError`, `DuplicatedHeaderColumn`, `WrongNumberOfFieldsError` |
| `Result.java` | Output of the analysis: generated content plus the list of errors |
| `Main.java` | Entry point: reads the file, runs the visitor, prints errors with a caret under the wrong column, or writes the output |

**Input:** `csv/files/<file>.csv`  
**Output:** `build/out/<file>.json`

```text
$ make run-csv FILE=csv/files/semi_error.csv
[Duplicated column] Column names can't be duplicated
(Line 1, Col 37)
Nombre;Nivel;    ;Servidor;Rol;Gremio;Gremio
                                     ^
```

---

### `2` — Hand-Written Jasmin

> Twelve small programs written directly in Jasmin assembly to learn the JVM stack machine before generating code
> for it.

| Program | Shows |
|---|---|
| `Imprimir.j`, `Vacio.j` | Minimal class structure and printing through `System.out` |
| `Multiplicacion.j`, `OperacionLogica.j` | Arithmetic and comparisons on the operand stack |
| `ConcatStringEntero.j` | String and integer concatenation with `StringBuilder` |
| `IfsAnidados.j`, `While.j`, `For.j` | Control flow with labels and conditional jumps |
| `FuncionSinParams.j`, `FuncionUnParam.j`, `FuncionVariosParam.j`, `FuncionEntero.j` | Static methods, parameters, local slots and return values |

**Input:** `jasmin/<Program>.j`  
**Output:** `build/jasmin/<Program>.class`

---

### `3` — E++ Compiler

> Compile E++ programs into Jasmin, with type checking, nested scopes and readable error messages.

| File | Description |
|---|---|
| `eppLexer.g4` | Tokens: keywords, literals (`int`, `float`, `bool`, `string`), operators, block markers and comments |
| `eppParser.g4` | Syntax: declarations, assignments, `if`/`else`, `while`, `for`, expressions with precedence, functions |
| `SemanticVisitor.java` | Type checking and Jasmin code generation in a single pass |
| `SymbolTable.java` | Stack of scopes with lookup from the innermost outwards, used for shadowing |
| `Symbol.java`, `EppType.java` | A variable (name, type, local slot) and the language types |
| `EppSemanticError.java` | Sealed interface for `UndefinedSymbolError`, `SymbolRedeclarationError`, `IncompatibleTypesError`, `OperationTypeError`, `LiteralTypeError` |
| `EppSemanticResult.java` | Generated code, errors and number of local slots |
| `Main.java` | Entry point: compiles the file and wraps the code in a class with a `main` method, or prints the errors |

**Input:** `epp/files/<program>.epp`  
**Output:** `build/out/<program>.j` and `build/out/<program>.class`

#### The language

| Construct | Syntax |
|---|---|
| Declaration | `asignar x = 10;P` (type inferred from the value) |
| Assignment | `x = x + 1;P` |
| Print | `mostrar x;P` |
| If / else | `cond ??? si -> … terminar no -> … terminar` |
| While | `cond ??? mientras -> … terminar` |
| For | `para (asignar i = 0, i < n, i = i + 1) -> … terminar` |
| Operators | `+ - * /` with parentheses, `> < == !=`, `+` on strings |
| Literals | `42`, `2.5`, `verdadero` / `falso`, `"text"` |
| Comments | `# until the end of the line` |

Float literals cannot end in zero: `2.5` and `2.` are valid, `2.0` is not.

---

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/h0l0n/epp-to-jasmin-compiler.git
cd epp-to-jasmin-compiler
```

### 2. Install a JDK

You need **JDK 21 or later**. ANTLR and Jasmin are already in [`lib/`](lib), and the parsers are generated from the
grammars during the build, so nothing else is needed.

```bash
java -version   # 21 or later
```

### 3. Build

```bash
make            # generates the parsers and compiles both compilers into build/
```

---

## 🏃 Running Examples

```bash
# E++ -> Jasmin -> .class -> run
make run-epp FILE=epp/files/bucles_y_condicionales.epp
make run-epp FILE=epp/files/test_shadowing.epp
make run-epp FILE=epp/files/test_type_coercion.epp

# E++ programs that fail on purpose (semantic errors)
make run-epp FILE=epp/files/fallos_declaraciones.epp

# CSV -> JSON-style output
make run-csv FILE=csv/files/comma_csv.csv

# Assemble and run a hand-written Jasmin program
make run-jasmin FILE=jasmin/FuncionVariosParam.j

# Remove everything generated
make clean
```

The generated `.j` file is kept in `build/out/` so you can read the assembly. The class name comes from the file name;
pass `NAME=…` if the file name is not a valid Java identifier.

**Windows (PowerShell):**

```powershell
.\build.ps1 -Modulo epp -GenerateAntlr $true -LexerParserSeparated $true   # needs the antlr4 command
.\run_compiler.ps1 -build $false -modulo epp -mainClass Main -fileName bucles_y_condicionales.epp -destName bucles_y_condicionales.j
.\jasmin_run.ps1 -file bucles_y_condicionales.j -jasminDir epp\files\jasmin
```

---

## 🧪 Test Programs

| Program | Expected result |
|---|---|
| `bucles_y_condicionales.epp`, `declaraciones.epp`, `test_shadowing.epp`, `test_slot_reuse.epp`, `test_string_concat.epp`, `test_type_coercion.epp` | ✅ Compile and run |
| `fallos_declaraciones.epp`, `test_scope_simple.epp`, `test_for_scope.epp` | ❌ Semantic errors on purpose (redeclarations, variables used outside their scope) |
| `funciones.e++`, `mientras.e++`, `operaciones.e++` | ❌ Syntax samples from an earlier stage: they use undeclared variables, so they stop at the semantic check |
| `hexadecimal.e++` | ❌ Stops at the parser (hexadecimal literals are not supported) |
| `test_scopes.epp` | ⚠️ Early test with a syntax error (`si 1 == 1`) and an infinite `while` loop |

`epp/files/jasmin/` holds some of the generated Jasmin files, for reference.

---

## 📁 Project Structure

```
epp-to-jasmin-compiler/
├── csv/                     # part 1: CSV validator
│   ├── src/                 # csv.g4, visitor, error records, Main
│   └── files/               # valid and invalid CSV samples
├── jasmin/                  # part 2: hand-written Jasmin programs
├── epp/                     # part 3: E++ compiler
│   ├── src/                 # grammars, SemanticVisitor, SymbolTable, error records, Main
│   └── files/               # E++ test programs
│       └── jasmin/          # generated Jasmin, for reference
├── lib/                     # antlr4-4.13.2-complete.jar, jasmin.jar
├── doc/                     # report (PDF and LaTeX source, in Spanish)
├── build/                   # ⚠ gitignored — generated parsers, classes and outputs
├── Makefile                 # Linux/macOS build and run
├── build.ps1                # Windows build
├── run_compiler.ps1         # Windows: run a compiler
├── jasmin_run.ps1           # Windows: assemble and run a .j file
├── LICENSE
└── README.md
```

---

## 🗺️ Features

| Feature | Status |
|---|---|
| CSV validation and JSON-style output | ✅ Done |
| Hand-written Jasmin examples | ✅ Done |
| Types `int`, `float`, `bool`, `string` with inference | ✅ Done |
| `if`/`else`, `while`, `for` | ✅ Done |
| Nested scopes, shadowing and local slot reuse | ✅ Done |
| `int → float` promotion and string concatenation | ✅ Done |
| Semantic error reporting with positions | ✅ Done |
| Functions (`asignar f(a, b) -> … devolver …;P terminar`) | 🚧 Parsed, code generation not implemented (part 2 shows the target code) |
| Hexadecimal literals | ❌ Recognised by the lexer, not accepted by the parser |

---

## 📌 Notes

- All commands assume you run them from the **project root**.
- After a **syntax error**, ANTLR reports it, but the semantic pass can then stop with a `NullPointerException`
  instead of a clean message.
- An **empty program** generates `.limit locals 0`, which the JVM rejects.
- The code is kept as it was graded; these two issues are known and documented rather than fixed.
- The full report (82 pages, in Spanish) is in [`doc/Compiladores_PL3.pdf`](doc/Compiladores_PL3.pdf). It covers the
  design of each part and the generated code.

---

## 📄 License

This project is open-source and available under the [MIT License](LICENSE). The jars in [`lib/`](lib) are third-party
software under their own licenses: ANTLR 4 (BSD-3-Clause) and Jasmin.

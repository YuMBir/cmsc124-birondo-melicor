# Atelier

## Creators

- Yuan Miguel C. Birondo (YuMBir)
- Meka Synova Z. Melicor (Meka-Sy)

## Overview

Greetings wizard! Found yourself in the modern world without any place to utilize the skills and theory you've built up?  
Worry not! Atelier provides a programming language for you and your archaic companions to use your skills in the modern world!  
You see, programming is no different from casting a spell.

It follows a functional programming approach.
## Host language and build

- Host language: Kotlin 2.0.20
- Version metadata: [file that pins it, e.g. rust-toolchain.toml, go.mod]
- Build: `./build.sh`
- [Anything a fresh clone needs to know.]

## Running it

| Command | What it does |
|---|---|
| `./run <file>` | Executes a program (same as `--exec`). Stops at the first runtime error. |
| `./run --exec <file>` | Explicit form of the default mode. |
| `./run --tokenize <file>` | Prints the token stream. |
| `./run --parse <file>` | Prints the parsed tree. |
| `./run --eval <file>` | Evaluates each statement and prints the value of every expression statement. A runtime error is reported, then evaluation continues with the next statement. |
| `./run --print <file>` | Prints the source back out. |
| `./run` | Starts the REPL. Prints tokens, AST and evaluation for each line. An empty line exits; the REPL also exits after 100 lines. |

Exit codes: 0 script successfully executes, 65 lexical error, syntax error, or empty program (also bad CLI usage: wrong argument count, unknown flag, unreadable file), 70 runtime error.


Exit codes: 0 script successfully executes, 65 [when], 70 [when].

## File extension

`[.spell]`  
*Just like a page in your spellbook*

## Lexical structure

### Keywords


| Keyword    | Purpose                                    |
|------------|--------------------------------------------|
| `circle`   | function declaration                       |
| `sigil`    | variable                                   |
| `whilst`   | while loop                                 |
| `manifest` | return for functions                       |
| `scry`     | condition checker, basically an if         |
| `else`     | default branch for scry                    |
| `invoke`   | used to call circles                       |
| `etch`     | prints to console for diagnostic purposes  |
| `true`, `false` | boolean literals                      |
| `null`     | nil literal                                |
| `and`, `or`| logical operators                          |

### Operators

Precedence: 1 = loosest. `=` is not an operator: assignment is a statement (`IDENTIFIER = <expr>`), so it has no precedence and cannot be nested inside an expression.

| Operator                         | Category                  | Operands | Associativity | Precedence |
|----------------------------------|---------------------------|----------|---------------|------------|
| `or`                             | logical                   | binary   | left          | 1          |
| `and`                            | logical                   | binary   | left          | 2          |
| `==`, `!=`                       | comparison, equality      | binary   | left          | 3          |
| `<`, `>`, `<=`, `>=`             | comparison, relational    | binary   | left          | 4          |
| `+`, `-`                         | arithmetic, additive      | binary   | left          | 5          |
| `*`, `/`                         | arithmetic, multiplicative| binary   | left          | 6          |
| `-`                              | arithmetic, negation      | unary (prefix) | right   | 7          |
| `!`                              | logical, negation         | unary (prefix) | right   | 7          |
| `invoke f(...)`                  | call (chained calls allowed) | postfix on callee | left | 8       |
| `(`, `)`                         | grouping                  | n/a      | n/a           | 9 (tightest) |


### Literals

| Kind | Syntax                                   | Produces |
|---|------------------------------------------|---|
| number | e.g. `42`, `3.14`                        | `42.0` `3.14` *stored as doubles* |
| string | `"hello"`; multline strings are accepted | `hello` *escapes supported: `\n`, `\t`, `\"`, `\\`; any other escape is a lexical error* |
| boolean | `true`, `false`                          | boolean `true` and boolean `false` |
| nil | `null`                                   | `null` |

### Identifiers

- Start characters: letters (`a-z`, `A-Z`)
- Continue characters: letters, digits `0-9`, `_`
- Case-sensitive: YES
- `-` is NOT part of an identifier: `my-variable` scans as `my`, `-`, `variable`
- Cannot start with a digit (`3variable` is a lexical error) or `_`
- Keywords (above) cannot be used as identifiers

### Comments

- Line comments: `// Inline Comments`
- Block comments: `/* Block Comments */`
- Nesting: NOT SUPPORTED
- Harness note: `comment_prefix` in `tests/lab*/manifest.json` is set to `//` (lab3 also lists `/*` with suffix `*/`).

## Whitespace and termination

## Whitespace and termination

- Whitespace significant: spaces, tabs and `\r` are ignored; newlines are significant because they terminate statements
- Statement terminator: Newline `\n` or `;`  
  *Line breaks are normalized to `LF` on file read*
- The terminator may be omitted before a closing `}`
- Block delimiters: `{}` (the `{` of a `circle`, `scry`, `else` or `whilst` body must be on the same line as the `)` or keyword before it)
- Grouping delimiters: `()`

## Token output format

```
Token(type=STRING, lexeme="this is\na multiline", literal=this is\na multiline, line=1:2)
```

- type = token type
- lexeme = the string that was read (newline, tab characters inside strings are shown escaped)
- literal = the value the token carries (`42.0` for `42`, decoded text for strings, `true`/`false` for booleans, `null` otherwise)
- line = formatted as startline:endline, mainly utilized by multiline strings

## Grammar

```
letter ::= "A" | "B" | "C" | "D" | "E" | "F" | "G"
       | "H" | "I" | "J" | "K" | "L" | "M" | "N"
       | "O" | "P" | "Q" | "R" | "S" | "T" | "U"
       | "V" | "W" | "X" | "Y" | "Z" | "a" | "b"
       | "c" | "d" | "e" | "f" | "g" | "h" | "i"
       | "j" | "k" | "l" | "m" | "n" | "o" | "p"
       | "q" | "r" | "s" | "t" | "u" | "v" | "w"
       | "x" | "y" | "z" ;
 
digit ::= "0" | "1" | "2" | "3" | "4" | "5" | "6" | "7" | "8" | "9" ;
 
symbol ::= "[" | "]" | "{" | "}" | "(" | ")" | "<" | ">"
       | "'" | '"' | "=" | "|" | "." | "," | ";" | "-"
       | "+" | "*" | "?" | "\n" | "\t" | "\r" | "\f" | "\b" ;
 
character ::= letter | digit | symbol | "_" | " " ;
IDENTIFIER ::= letter { letter | digit | "_" } ;
 
<program>      ::= <stmtList> EOF
<stmtList>     ::= { <terminator> } { <declaration> <terminator> { <terminator> } } [ <declaration> ]
<terminator>   ::= NEWLINE | SEMICOLON
<block>        ::= LEFT_BRACE <stmtList> RIGHT_BRACE
<declaration>  ::= <block> | <varDecl> | <assignment> | <funDecl> | <statement>
<statement>    ::= <printStmt> | <ifStmt> | <whileStmt> | <returnStmt> | <exprStmt>
<varDecl>      ::= SIGIL IDENTIFIER [ EQUAL <topExpr> ]
<assignment>   ::= IDENTIFIER EQUAL <topExpr>
<printStmt>    ::= ETCH LEFT_PAREN <topExpr> RIGHT_PAREN
<ifStmt>       ::= SCRY LEFT_PAREN <topExpr> RIGHT_PAREN <block> [ ELSE <block> ]
<whileStmt>    ::= WHILST LEFT_PAREN <topExpr> RIGHT_PAREN <block>
<funDecl>      ::= CIRCLE IDENTIFIER LEFT_PAREN [ <params> ] RIGHT_PAREN <block>
<params>       ::= IDENTIFIER { COMMA IDENTIFIER }
<returnStmt>   ::= MANIFEST [ <topExpr> ]
<exprStmt>     ::= <topExpr>
 
<topExpr>      ::= <logicOr>
<logicOr>      ::= <logicAnd> { OR <logicAnd> }
<logicAnd>     ::= <equality> { AND <equality> }
<equality>     ::= <relational> { ( EQUAL_EQUAL | NOT_EQUAL ) <relational> }
<relational>   ::= <expression> { ( GREATER | GREATER_EQUAL | LESS | LESS_EQUAL ) <expression> }
<expression>   ::= <addTerm>
<addTerm>      ::= <mulTerm> { ( PLUS | MINUS ) <mulTerm> }
<mulTerm>      ::= <unaryTerm> { ( STAR | SLASH ) <unaryTerm> }
<unaryTerm>    ::= ( MINUS | BANG ) <unaryTerm> | <invokeTerm>
<invokeTerm>   ::= INVOKE <primary> <callArgs> { <callArgs> } | <primary>
<callArgs>     ::= LEFT_PAREN [ <arguments> ] RIGHT_PAREN
<arguments>    ::= <topExpr> { COMMA <topExpr> }
<primary>      ::= NUMBER | STRING | TRUE | FALSE | NIL | IDENTIFIER | LEFT_PAREN <topExpr> RIGHT_PAREN
```

## Parse output format

```
(+ 1.0 (* 2.0 3.0))
```

- Numbers print as doubles: `1.0`; strings print in quotes: `"hi"`
- Groupings print as: `(group <expression>)`
- Unary and binary operations print as: `(- 4.0)`, `(! x)`, `(+ 1.0 2.0)`

| Construct | Prints as |
|---|---|
| `sigil x = 1` | `(sigil x 1.0)` |
| `sigil x` | `(sigil x)` |
| `x = 2` | `x = 2.0` |
| `etch(x)` | `etch (x)` |
| `scry (c) { ... }` | `scry (c){` newline body newline `}` (an `else` block is not printed) |
| `whilst (c) { ... }` | `whilst (c){` newline body newline `}` |
| `circle f(a, b) { ... }` | `(circle f (a b) {...})` |
| `manifest 7` / `manifest` | `(manifest 7.0)` / `(manifest)` |
| `invoke f(1, 2)` | `(call f 1.0 2.0)` |
| `invoke f(1)(2)` | `(call (call f 1.0) 2.0)` |
| `{ ... }` | `{` statements joined by newlines `}` |

## Semantics

### Values and types

| Atelier value | Host (Kotlin) representation |
|---|---|
| number | `Double` |
| string | `String` |
| boolean | `Boolean` |
| nil | `null` |
| circle (user function) | `UserFunction` (implements `Callable`; holds its declaration and its closure `Environment`) |
| native function | `Callable` implementation [TODO: class name from NativeFunctions.kt] |
| native function | one `Callable` class per native: `TimeRune`, `ProjectileRune`, `MoveRune`, `SizeRune`, `DuplicateRune`, `ReshapingRune` |
| projectile | `Projectile` (holds a `Coords` and a `Dimensions`) |

### Value printing

- Numbers: `1.0` &mdash; Numbers are handled as doubles and printed as doubles
- Nil: `null`
- Booleans: `true`, `false`
- Strings: printed raw, without quotes, by `etch` and `--eval` (`etch("hi")` prints `hi`). Quotes only appear in `--parse` output.
- Circles: `<circle name>`
- Projectiles: `<Type: Projectile, Element: FIRE, Shape: SPHERE, Coords: <Coords x:0.0, y:0.0, z:0.0>, Dimensions: <Dimensions length:1.0, width:1.0, height:1.0>>`

### Truthiness

| Value                                  | Truthiness |
|----------------------------------------|------------|
| `""`                                   | False      |
| `" "`                                  | True       |
| `"hello"`                              | True       |
| `true`                                 | True       |
| `false`                                | False      |
| `0`                                    | False      |
| `1`                                    | True       |
| `99`                                   | True       |
| `NaN`                                  | False      |
| `nil/null`                             | False      |
| circles, native functions, projectiles | True |


### Operator semantics

- Arithmetic: `-`, `*`, `/` require two numbers (`Operands must be numbers.`)
- `+` on two numbers: addition; on two strings: concatenation
- Mixed types: `+` with a string on either side converts the other side to a string (`"Number: " + 2` gives `Number: 2.0`); any other mix is a runtime error (`Operands must be two numbers or two strings.`)
- Unary `-` requires a number (`Operand must be a number.`); unary `!` uses truthiness
- Comparison (`< <= > >=`): numbers only (`Operands must be numbers.`)
- Equality across types: false, no coercion (`1 == "1"` is `false`, `null == false` is `false`, `5.0 == 5` is `true`)
- Division by zero: runtime error (`Division by zero.`)
- `and` / `or` short-circuit: the right side is not evaluated when the left side decides the result

### Scope and bindings

- Redeclaration in the same scope: Error (`Variable 'x' already defined in this environment.`)
- Uninitialized variable holds: `null`
- Shadowing: Block scope: an inner declaration hides an outer binding of the same name until its block ends; the outer binding is untouched and visible again afterward
- Assignment updates the innermost existing binding and never creates one
- Undefined name (read or assignment): runtime error (`Undefined variable 'x'.`) with exit 70
- A `sigil` initializer is evaluated before the name is defined, so `sigil x = x + 1` inside a block reads the outer `x`
- Lexical scoping: a circle body resolves names where the circle was written, not where it is called
- Every call gets a fresh environment whose parent is the circle's closure; parameters are local
- A bare `{ ... }` block creates a new scope. `scry` and `whilst` bodies do NOT (see Known limitations)

### Control flow and functions

- Logical operators return: booleans (`1 and 2` gives `true`, `null or "hi"` gives `true`)
- Dangling else binds to: not applicable, bodies always use braces and `else` accepts only a block, so an `else` always belongs to the `scry` right before it
- Closure capture of a loop variable: shared. `whilst` has no per-iteration variable, so closures capture the same binding [TODO: confirm once the `whilst` scope decision is made]
- Function with no return statement produces: `null` (a bare `manifest` also produces `null`)
- Arity mismatch: runtime error `Expected N arguments but got M.`, reported at the closing `)` of the call, exit 70
- Calling something that is not a circle: runtime error `Can only invoke circles.`, exit 70
- `manifest` outside a circle: runtime error `Can't manifest outside of a circle.`, exit 70
- Recursion too deep: runtime error `Stack overflow: recursion too deep.`, exit 70
- Calls always use `invoke`; `invoke makeAdder(2)(3)` chains

## Native functions

All natives are called with `invoke`, like circles. Arity and not-callable errors go through the same check as user circles.
Every native prints something to the console show its effect in the intended domain.

*Derived from tests/lab5/native_functions; fill the TODOs from NativeFunctions.kt.*

| Name | Arguments | Returns | Notes                                                                                                                                                                                                                                                              |
|---|---|---|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `timeRune` | 1 number (seconds, not negative) | nil | Sleeps for that many seconds, then prints `Waited for <n> seconds`. Blocks the whole program while it waits as it uses kotlin's `Thread.sleep()`.                                                                                                                  |
| `projectileRune` | 1 string (element, e.g. `"FIRE"`) | projectile | Prints `created Projectile of element <element> at <Coords ...>`. Starts at origin, which is basically from where the spell is casted, shape `SPHERE`, dimensions 1.0 x 1.0 x 1.0. There's predefined valid set of elements, any string is accepted as an element. |
| `duplicateRune` | 1 projectile | new projectile | Independent copy: moving or resizing one does not affect the other. Prints `duplicated Projectile of element <element>`.                                                                                                                                           |
| `moveRune` | projectile, x, y, z (projectile + 3 numbers) | nil | Adds the offsets to the current coordinates (calls accumulate). Prints `moved Projectile of element <element> by x, y, z`.                                                                                                                                         |
| `sizeRune` | projectile, 1 number (1 or more) | nil | Multiplies length, width and height by the number (repeated calls compound). Values below 1 are rejected, so a projectile can only grow. Prints `scaled Projectile of element <element> by <n> degrees`.                                                           |
| `reshapingRune` | projectile, 1 string (shape, e.g. `"CUBE"`) | nil | Changes the shape. There's no predefined valid set of shapes, any string is accepted as a shaoe. Prints `reshaped Projectile of element <element>, to <shape>`.                                                                                                    |
- Native names cannot be redefined or shadowed
- Projectiles are mutable and compare by identity: `sigil b = a` makes both names refer to the same projectile, and two projectiles are equal only if they are the same object; use `duplicateRune` to get a copy
- Natives are `Callable` values, so they can be stored and passed around like circles (`sigil f = moveRune`)
- Errors raised inside a native are runtime errors (exit 70) reported at the closing `)` of the call:

## Errors and diagnostics

Message format:

```
Scanner: [line 1] Error: Unterminated string.
Parser: [line 1:1] Invalid assignment target.
[line 4] Runtime error: Expected 2 arguments but got 1.
```

- Scanner errors print as `Scanner: [line N] Error: <message>`
- Parser errors print as `Parser: [line start:end] <message>`
- Runtime errors print as `[line N] Runtime error: <message>`

| Failure | Exit code |
|---|---|
| lexical error | 65 |
| syntax error | 65 |
| empty program | 65 |
| runtime error | 70 |

## Testing conventions


| Folder | Activity | Mode | Flag |
|---|---|---|---|
| tests/lab1 | Scanner | sidecar | `--tokenize` |
| tests/lab2 | Parser | sidecar | `--parse` |
| tests/lab3 | Evaluator | inline | `--eval` |
| tests/lab4 | Context | inline | none |
| tests/lab5 | Functions | inline | none |


Lab 5 tests (`tests/lab5`), by topic:

```
calls and returns : f_greet_func, f_basic, f_manifest, f_no_result, f_arity_error
closures          : f_closure_add, f_counter, f_mutable_closure, f_higher_order, f_higher_order_call
scoping           : f_lexical, f_new_local_state, f_error_local_var
recursion         : f_recursion, f_mutual_recursion
control flow      : f_conditions, f_loop, f_zero_iteration_loop, f_manifest_scry
short-circuiting  : f_short_and, f_short_or, f_short_side_effect, f_error_and, f_error_or, f_logic_values
native functions  : native_functions/f_time, f_projectile, f_duplicate, f_move, f_size, f_reshaping
```

Run locally with:

```bash
curl -sSL https://raw.githubusercontent.com/WhiteLicorice/cmsc-124-harness/v1.1/run_tests.py -o run_tests.py
./build.sh
python3 run_tests.py tests/lab1
```

## Sample code

Closures:

```
circle makeCounter() {
    sigil count = 0
    circle increment() {
        count = count + 1
        manifest count
    }
    manifest increment
}
 
sigil counter = invoke makeCounter()
etch(invoke counter())
etch(invoke counter())
 
sigil other = invoke makeCounter()
etch(invoke other())
etch(invoke counter())
```

Output:

```
1.0
2.0
1.0
3.0
```

Recursion:

```
circle fib(n) {
    scry (n <= 1) {
        manifest n
    }
    manifest invoke fib(n - 1) + invoke fib(n - 2)
}
etch(invoke fib(10))
```

Output:

```
55.0
```

Native functions:

```
sigil a = invoke projectileRune("FIRE")
sigil b = invoke duplicateRune(a)
invoke moveRune(a, 0, 10, 0)
etch(a)
etch(b)
```
Output:

```
created Projectile of element FIRE at <Coords x:0.0, y:0.0, z:0.0>
duplicated Projectile of element FIRE
moved Projectile of element FIRE by 0.0, 10.0, 0.0
<Type: Projectile, Element: FIRE, Shape: SPHERE, Coords: <Coords x:0.0, y:10.0, z:0.0>, Dimensions: <Dimensions length:1.0, width:1.0, height:1.0>>
<Type: Projectile, Element: FIRE, Shape: SPHERE, Coords: <Coords x:0.0, y:0.0, z:0.0>, Dimensions: <Dimensions length:1.0, width:1.0, height:1.0>>
```

## Design rationale

[Why the language is the way it is. Cover the choices that surprised you, the
features you cut, and the decisions you reversed. Specific reasons, not
approval of your own work.]

## Known limitations

- No `else scry` chaining: `else` must be followed by a block
- `scry` and `whilst` bodies run in the enclosing scope. This means `sigil` declared inside a `whilst` body fails with "already defined" on the second iteration, and a `sigil` declared inside a `scry` body stays visible after it
- `--parse` does not print the `else` block of a `scry`
- Assignment is a statement. `a = b = 1` and `etch(a = 1)` will give syntax errors.
- Block comments do not nest
- Bad command-line usage (wrong argument count, unknown flag, unreadable file) exits with 65, the same code as syntax errors
- `5.` and `.5` are not valid numbers
- `manifest` outside a circle is only reported when that line actually runs
- `timeRune` blocks the whole program while it sleeps

## Changelog


| Activity | What changed in the language                                                                                                                                                                                                                                                              |
|----------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Lab 1 | Token outputs; literal representation; valid identifiers; keywords; comments; basic keyword syntax                                                                                                                                                                                        |
| Lab 2 | Parser; operator precedence; base grammar and syntax                                                                                                                                                                                                                                      |
| Lab 3 | Evaluator for expressions; runtime error handling; type promotion and concatenation for the `+` operator                                                                                                                                                                                  |
| Lab 4    | Expressions aren't all wrapped in `args` anymore; Seperated expressions and statements classes for the parser; added `sigil` declarations, assignment statements, `etch`, and block scoping                                                                                               |
| Lab 5    | Added control flow (`scry` / `else`, `whilst`) and functions (`circle`, `invoke`, `manifest`); lexical closures; chained calls; native functions (`timeRune`, `projectileRune`, `duplicateRune`, `moveRune`, `sizeRune`, `reshapingRune`) with reserved names. Short-circuit `and` / `or` |

# Atelier

## Creators

- Yuan Miguel C. Birondo (YuMBir)
- Meka Synova Z. Melicor (Meka-Sy)

## Overview

Greetings wizard! Found yourself in the modern world without any place to utilize the skills and theory you've built up?  
Worry not! Atelier provides a programming language for you and your archaic companions to use your skills in the modern world!  
You see, programming is no different from casting a spell.

It follows a functional programming approach. Everything you write is made to do something, and give you a result that you can see.

This language features the native rune functions, allowing wizards to continue practicing their spellcasting sequences without worrying about modern laws hindering their activities

## Host language and build

- Host language: Kotlin 2.0.20
- Version metadata: `build.gradle.kts`
- Build: `./build.sh`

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


**Lab 0 (`tests/lab0`)**

| Test | Proves |
|---|---|
| hello | the build runs end to end: `etch` prints the team's credit line (sidecar expected output) |

**Lab 1 (`tests/lab1`, `--tokenize`, sidecar)**

| Test | Proves |
|---|---|
| keywords | `3variable` is a lexical error (exit 65) while `variable3`, `my+variable` and `this + that` scan normally |
| numbers | integer and decimal literals become doubles; `3.toString` is a lexical error (exit 65) |
| operators | every one- and two-character operator and delimiter scans to the right token (`<=`, `>=`, `==`, `!=`, `=`, `:` and so on) |
| boolean | `sigil`, `etch`, `==`, `true` and `!false` produce the right token types |
| multiline | a string may span lines (`line=1:2`) and `\n` inside a string is decoded |
| strings/edge_cases | empty string, escaped backslash and quote, `007` becomes `7.0`, `5.` and `.5` split into number + `.`, no-space `greeting="hello"`, trailing comment without a newline |
| strings/new_cases | unknown escapes (`\s`, `\i`) reject the string, escaped quotes and backslashes decode, `@` and a bare `\` are unexpected characters (exit 65) |
| strings/unterminated | a missing closing quote is a lexical error (exit 65) but the string token is still emitted |
| strings/escapes | despite the name, this covers comments: a line comment, plain words, and a block comment spanning lines all produce no tokens beyond newlines |
| loops/logic | `whilst`, `scry`, `and`, `or`, `<=` and `>=` scan to their own token types |
| loops/with_comments | line and block comments are skipped; `print` is an ordinary identifier, not a keyword |

**Lab 2 (`tests/lab2`, `--parse`, sidecar)**

| Test | Proves |
|---|---|
| base_cases/p_math | `*` and `/` bind tighter than `+` and `-`, binary operators are left-associative, repeated unary minus nests, grouping prints as `(group ...)` |
| base_cases/p_logic | `and` / `or` are left-associative, comparison binds tighter than `and`, `and` binds tighter than `or` |
| base_cases/p_comparison | relational operators are left-associative (`1 < 2 <= 3` nests to the left) and bind tighter than `and` |
| base_cases/p_logic_inside_paren | groups can hold arithmetic, comparison and logical expressions, and `!` applies to a group |
| design_decision/p_terminator | newlines and `;` both end a statement, and blank lines are ignored |
| design_decision/p_trailing_semicolons | `2 + 3;;;` still prints the first statement, but the extra `;` is a syntax error (exit 65) |
| design_decision/p_two_expr_one_line | two expressions with no terminator between them is a syntax error (exit 65) |
| design_decision/p_empty | an empty program is rejected (exit 65) with no output |
| rejected_cases/p_empty_paren | `()` is a syntax error (exit 65) |
| rejected_cases/p_unclosed_paren | `(2 + 3` is a syntax error (exit 65) |
| rejected_cases/p_unmatched_paren | the parser recovers after a bad line: the unclosed first line is dropped, the second line's tree still prints, and the stray `)` makes the exit code 65 |

**Lab 3 (`tests/lab3`, `--eval`, inline)**

| Test | Proves |
|---|---|
| e_base_case | literals evaluate to themselves: numbers as doubles, raw strings, empty string, booleans, `null` |
| e_math_operations | `+ - * /` and grouping give the right values; `3/0` is a runtime error |
| e_negation | unary `-` works on numbers and groups; on a string it is a runtime error |
| e_comparison | `< <= > >=` on numbers, including the equal edge |
| e_in_equality | `==` / `!=` across types: no coercion, `null == null`, `null == false` is false, `5.0 == 5` is true |
| e_and / e_or | logical operators combine comparisons; `true and (1/0)` shows the right side is evaluated when needed |
| e_truthiness | `!` on each kind of value matches the truthiness rule (`""`, `0`, `null` false; `" "`, `1`, `99` true) |
| e_concat | string `+` string, escapes in the output, and a number is converted when the other side is a string |
| e_static_missing_newline | `1 2` is a syntax error (exit 65) |
| e_static_paren | an unclosed `(` is a syntax error (exit 65) |
| e_static_string | an unterminated string is a lexical error (exit 65) |

**Lab 4 (`tests/lab4`, inline, no flag)**

| Test | Proves |
|---|---|
| c_print | `etch` prints strings, arithmetic results, numbers and `null` |
| c_declaration_without | a `sigil` with no initializer holds `null` |
| c_identifier | variables work in expressions and comparisons, can be reassigned, and names can contain digits |
| c_assignment | assignment updates a variable, a value can be copied between variables, and a declared-but-empty variable can be assigned later |
| c_transfer_value | values copy between variables (including from inside a block), and the copy compares correctly |
| c_block | assignments inside a block change the outer variable, and `sigil mask;` accepts a `;` terminator |
| c_shadowing | an inner `sigil` hides the outer one and the outer value is back after the block |
| c_nested | nested blocks can read every enclosing variable |
| c_inner_assign_after_shadow | assigning after shadowing changes the inner variable, not the outer one |
| c_re-initialize | an initializer is evaluated before the name exists, so `sigil x = x + 1` reads the outer `x` |
| c_block_terminator | despite the name, this covers scope end: a variable declared in a block is undefined after it (runtime error, exit 70) |
| c_truthiness | booleans, `!`, `==`, `and` and `or` work through variables |
| c_equal_error | `1=2` is a syntax error (`Invalid assignment target.`) |
| c_error_assign | `sigil x 5` is a syntax error |
| c_missing_paren | an unclosed `(` inside a block is a syntax error |
| c_error_assignment | `sigil x =` with no value is a syntax error (the file has no `.spell` extension, so the harness skips it) |

**Lab 5 (`tests/lab5`, inline, no flag)**

| Test | Proves |
|---|---|
| f_basic | a circle can read a global and be called repeatedly inside a `whilst` |
| f_greet_func | parameters are local (a parameter can share a name with a global) and strings concatenate |
| f_manifest | `manifest` returns a value; a call used as a statement still runs its side effects |
| f_no_result | a circle without `manifest`, and a bare `manifest`, both produce `null` |
| f_arity_error | too few arguments is a runtime error with the expected message |
| f_closure_add | closures capture parameters, separate closures stay independent, chained calls work |
| f_counter | a closure can mutate a captured variable (`;` terminators inside circles) |
| f_mutable_closure | captured state persists across calls and each `makeCounter` call has its own state |
| f_higher_order | a circle can be passed as an argument and invoked |
| f_higher_order_call | closures keep their captured bindings when passed through another circle |
| f_lexical | scoping is lexical, not dynamic: the callee sees the definition-site binding |
| f_new_local_state | each call gets a fresh environment, so locals reset |
| f_error_local_var | a circle's locals are not visible outside it |
| f_recursion | recursion works (`fib(10)` is `55.0`) |
| f_mutual_recursion | circles can call each other regardless of definition order |
| f_conditions | `scry` / `else`, including nested and no-else cases |
| f_loop | `whilst` loops, and a circle sees the updated global |
| f_zero_iteration_loop | a `whilst` with a false condition never runs its body |
| f_manifest_scry | `manifest` unwinds out of a `whilst` and a `scry` inside a circle |
| f_short_and / f_short_or | the right side of `and` / `or` is skipped when the left decides |
| f_short_side_effect | a skipped right side does not run its side effects |
| f_error_and / f_error_or | the right side is evaluated when needed (division by zero is raised) |
| f_logic_values | `and` / `or` return booleans and follow the truthiness rule |
| native_functions/* | output and effect of each native; `f_duplicate` shows a duplicate is independent |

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

### Design Philosophy
This language uses both technical lexicons familiar to programmers as well as archaic vocabulary familiar to wizards.
That is why despite being marketed towards a target audience with no experience in programming, it understands that as long as the syntax remains readable
and intuitive, it will have a reasonable learning curve especially since this target audience will at least have basic technical reasoning skills.
A functional approach was chosen because wizards write spells in circles and inscribe them within another circle, 
this language aims to emulate that with the functions representing the circles.

### Technical Design Decisions
- The syntax and semantics, as well as other details such as truthiness were borrowed and inspired from the host language kotlin.
- The way the `else` block grammar works is done in order to reduce ambiguity in regard to the ownership of the blocks, and to minimize changes within the scanner and parser.
- Sigils represent physical spaces in a spell circle, which is why it can't be redeclared.
- Using `invoke` to call functions instead of having it parsed in `primary()` follows the design philosophy and makes it easier to parse function calls
- The lack of predefined strings for native function arguments such as for elements and shapes is a representation of the volatility of magic. Because there is no strict set of shapes and elements, so it will be up to the wizard to define it.
- The rune functions chosen are the bare essentials, more complicated spells are intended to be a problem solved by the wizard, by utilizing control structures, recursion, and other programming techniques.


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

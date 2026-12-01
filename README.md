# Zoot compiler

A compiler for Zoot, a small teaching language with French keywords, written in Java with JFlex and CUP. It produces MIPS assembly that runs on the MARS simulator. Built in five stages (zoot0 to zoot4) for the compilation course at Université de Lorraine.

## Example

A test program from the zoot4 stage (function overloading, conditions):

```
variables
    entier n
fonctions
    booleen f()
    variables
        entier n
    debut
        n = 4;
        retourne (n % 2) == 0;
    fin

    booleen f(entier z)
    variables
        entier n1
    debut
        n1 = 4;
        z = 15;
        retourne (n1 % 2) == 0;
    fin

debut
    si f() alors
        ecrire "C'est pair!";
    sinon
        ecrire "C'est impair!";
    finsi
    si f(14) alors
            ecrire "C'est pair!";
    sinon
        ecrire "C'est impair!";
    finsi
fin
```

## What it does

- **Lexing and parsing**: JFlex lexer and CUP grammar for variables, functions, `entier` / `booleen` types, `ecrire`, `si / alors / sinon`, `repeter / jusqua`, `retourne`, and `et / ou / non`.
- **Semantic analysis**: symbol table with scopes, function signatures with overloading by parameters, type checks and error reporting.
- **Code generation**: MIPS assembly with stack frames for functions, local and global variables, and register allocation with Ershov numbers.
- **Tests**: 99 Zoot programs with expected outputs, plus JUnit tests.

## Stack

Java, JFlex, Java CUP, MARS 4.5, Make, JUnit 5.

## Building and testing

```bash
make          # builds build/<TARGET>.jar
make tests    # compiles every test program, runs it in MARS and diffs the output
make clean
```

Set `TARGET` in the `Makefile` to the stage you want (`zoot0` to `zoot4`).

## Authors

[Denys Shcherba](https://github.com/sstrigidae) and [Ivan Osadtsiv](https://github.com/noyorez), 2025.

# Java Loop Variable Scope

A small console example that prints a repeated pattern while demonstrating loop-variable scope.

## What the comments explain

The two sequential `for` loops each declare an `int i`. Because each declaration is scoped to its own loop, the same variable name can be reused here. The outer loop uses `j` to repeat the pattern three times.

## Run

Requires a Java Development Kit (JDK).

```sh
javac Program15.java
java Program15
```

Expected output (printed without line breaks):

```text
1234HaHa1234HaHa1234HaHa
```

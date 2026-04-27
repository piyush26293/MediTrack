# JVM Report

## Class Loader
The JVM loads `.class` files into memory using the Class Loader subsystem.

- **Bootstrap ClassLoader**: loads core Java classes (e.g., `java.lang.*`).
- **Platform (Extension) ClassLoader**: loads platform modules.
- **Application ClassLoader**: loads application classes from the classpath.

Class loading happens in three phases: **Loading**, **Linking** (verify, prepare, resolve), and **Initialization** (run static initializers).

## Runtime Data Areas

- **Heap**: stores objects and arrays; managed by the Garbage Collector.
- **Java Stack**: per-thread stack frames storing local variables, operand stack, and return info.
- **Method Area** (Metaspace in modern JVMs): stores class metadata, constant pool, method bytecode.
- **PC Register**: per-thread pointer to the current instruction.
- **Native Method Stack**: supports native (JNI) calls.

## Execution Engine
Executes bytecode using:

- **Interpreter**: runs bytecode instruction-by-instruction.
- **JIT Compiler**: compiles hot methods into native machine code for speed.

## JIT Compiler vs Interpreter
- **Interpreter** has low startup overhead but slower steady-state performance.
- **JIT** improves performance after warm-up by compiling frequently executed code paths.

## Write Once, Run Anywhere
Java source compiles to platform-independent **bytecode**. The same `.class` / `.jar` runs on any OS/CPU with a compatible JVM.


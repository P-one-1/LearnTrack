# What is JDK, JRE, JVM

## JDK(Java Development Kit)
* The JDK is a complete software development kit for Java, including everything you need to develop, compile, and package Java applications.
* It provides the compiler (javac), which compiles your .java files into bytecode (.class files).

## JRE(Java Runtime Environment)
* The JRE is a subset of the JDK and is used to run Java applications.
* It includes the JVM and core libraries required for running Java programs but doesn't include development tools like the compiler.
* When you execute your Java application, the JRE is responsible for running your bytecode in the JVM.

## JVM(Java Virtual Machine)
* The JVM is the part of the JRE that actually runs your Java bytecode on your machine.
* It abstracts your code from the underlying hardware and operating system, providing the "write once, run anywhere" capability.

# What is bytecode
* Bytecode is an intermediate representation of your Java code. When you write and compile a Java program, the Java compiler (javac) translates your source code (.java files) into bytecode (.class files).

# What does “write once, run anywhere” mean
* By compiling Java programs into bytecode, Java achieves its "write once, run anywhere" capability. The bytecode can be executed on any machine that has a Java Virtual Machine (JVM).
* The JVM interprets or compiles the bytecode into native machine code for execution. This means that the same bytecode can run on any operating system with a JVM.
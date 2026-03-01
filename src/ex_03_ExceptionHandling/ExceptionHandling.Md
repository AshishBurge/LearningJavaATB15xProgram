# 📘 Exception Handling – Java

## What is an Exception?
An **Exception** is an unexpected event that occurs during program execution and disrupts the normal flow of the program.
* It is represented in Java as an object that is thrown when an error condition occurs.

### When Does an Exception Occur?
* An exception occurs when:
* Invalid operation is performed (e.g., divide by zero)
* Invalid index is accessed in array
* File is not found
* Thread is interrupted
* External resource fails (file, DB, network, etc.)

If an exception is not handled properly, the program may terminate abruptly.

This package demonstrates the fundamentals of **Exception Handling in Java**, covering both:

* ✅ Runtime (Unchecked) Exceptions
* ✅ Compile-Time (Checked) Exceptions

---

# 1️⃣ [RunTimeExceptions.java](./RunTimeExceptions.java)

## 📌 What This Class Covers

This class demonstrates **Unchecked (Runtime) Exceptions**.

### Examples Covered:

* ArrayIndexOutOfBoundsException
* ArithmeticException

## 🔎 What It Shows

* Runtime exceptions are checked by JVM at runtime.
* Compiler does NOT force handling.
* If not handled → JVM terminates the program.
* Using try-catch allows program continuation.
* If runtime exception is not handled, remaining code does not execute.

---

# 2️⃣ [CompileTimeExceptions.java](./CompileTimeExceptions.java)

## 📌 What This Class Covers

This class demonstrates **Checked (Compile-Time) Exceptions**.

### Examples Covered:

* InterruptedException
* FileNotFoundException

## 🔎 What It Shows

* Checked exceptions are verified at compile time.
* Compiler forces handling.
* Must be handled using:

    * `try-catch`, OR
    * `throws` keyword.
* If a method declares exception using `throws`, the caller must handle or declare it (Exception Propagation).
* If not handled → compilation error.

---

# 🔥 Key Difference Demonstrated

| Runtime Exception          | Checked Exception               |
| -------------------------- | ------------------------------- |
| Checked by JVM             | Checked by Compiler             |
| No mandatory handling      | Mandatory handling              |
| Program stops if unhandled | Code won’t compile if unhandled |

---


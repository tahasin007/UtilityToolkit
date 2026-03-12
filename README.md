# UtilityToolkit

A **multi-module Android demo project** demonstrating **modular architecture** and **reusable libraries** in Kotlin/Java. This project shows how to structure multi-module Android projects and how to create reusable library modules with **JAR output**.

---

## Project PurposeUtilityToolkit

The main goal of this project is:

**Demonstrate how to create reusable libraries with JAR output**
- Provides standalone utility modules (`math-utils` and `text-utils`) that can be packaged as `.jar` files.
- These libraries can be used across multiple projects without including the full Android app module.

---


**Modules:**

- **math-utils**: Provides basic and advanced math functions (addition, factorial, prime checking, etc.)
- **text-utils**: Provides text formatting and analysis functions (capitalize, reverse, word/character count, etc.)
- **app**: Android module demonstrating how to integrate and use the utility libraries.

---

## Getting Started

### Build JARs for Utility Modules

Generate `.jar` files for `math-utils` and `text-utils`:

```bash
./gradlew :math-utils:createJar :text-utils:createJar

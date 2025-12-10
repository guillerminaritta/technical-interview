# Technical Interview Practice – Java & Selenium

This repository contains several small Java exercises and one basic Selenium + TestNG test.  
All classes in the `main` package are standalone logic challenges commonly used in technical interviews.

---

## 📂 Project Structure

src/
├── main/java/com.epam.training.guillermina_ritta/
│ ├── Factorial.java
│ ├── Fibonacci.java
│ ├── Main.java
│ ├── MaximumOfArray.java
│ ├── Palindrome.java
│ ├── ShortestWord.java
│ ├── StringBuilderUsage.java
│ ├── SumArray.java
│ ├── SumNonPrime.java
│
└── test/java/com.epam.training.guillermina_ritta/
├── LoginAutomation.java ← TestNG test (Selenium)
└── LoginPage.java ← Page Object (Selenium)

php-template
Copiar código

Each exercise focuses on core Java fundamentals:
- loops  
- conditionals  
- arrays  
- string manipulation  
- recursion  
- prime number logic  

Useful for practicing algorithmic thinking.

---

## 🧪 Selenium + TestNG Test

`LoginAutomation.java` demonstrates:

- WebDriver setup  
- Page Object Model (LoginPage)  
- Basic exception handling  
- Logging  
- Simple TestNG assertion after login  

---

## 📦 Dependencies (pom.xml)

```xml
<!-- Selenium WebDriver -->
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>4.21.0</version>
</dependency>

<!-- TestNG -->
<dependency>
    <groupId>org.testng</groupId>
    <artifactId>testng</artifactId>
    <version>7.9.0</version>
    <scope>test</scope>
</dependency>
```

▶️ How to Run Tests
From IntelliJ:

Load Maven dependencies

Right-click LoginAutomation → Run with TestNG

Or via console:

bash
Copiar código
mvn test

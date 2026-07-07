# Spring Framework - Set Collection Injection (XML Configuration)

This project demonstrates **Set Collection Injection** in the Spring Framework using **XML configuration**.

The example shows how to inject a `Set` of values into a Java POJO using the `<set>` element inside the Spring configuration file.

No annotations (`@Autowired`, `@Component`) are used. Everything is configured using classic XML configuration.

---

## 📚 What You'll Learn

- Spring IoC Container
- Dependency Injection (DI)
- XML Bean Configuration
- Set Collection Injection
- Property Injection
- Creating and Loading Beans
- Maven Project Structure

---

## 🛠 Technologies Used

- Java
- Spring Framework
- Maven
- Eclipse IDE

---

## 📂 Project Structure

```
src
│
├── main
│   ├── java
│   │   └── spring
│   │       └── injecting_set
│   │           ├── App.java
│   │           └── Course.java
│   │
│   └── resources
│       └── com
│           └── configuration
│               └── application-context.xml
```

---

## XML Configuration

```xml
<bean id="course" class="spring.injecting_set.Course">
    <property name="set">
        <set>
            <value>Java</value>
            <value>Python</value>
            <value>C++</value>
        </set>
    </property>
</bean>
```

---

## Java Code

```java
ApplicationContext context =
        new ClassPathXmlApplicationContext(
            "com/configuration/application-context.xml");

Course course = context.getBean("course", Course.class);

System.out.println(course);
```

---

## Expected Output

```
Course{
    set=[Java, Python, C++]
}
```

> **Note:** A `Set` does **not guarantee insertion order** unless you use an implementation like `LinkedHashSet`. Therefore, the output order may vary depending on the `Set` implementation.

---

## Key Concepts

### Set Collection Injection

Spring allows injecting multiple unique values into a Java `Set` using the `<set>` element.

Example:

```xml
<property name="set">
    <set>
        <value>Spring</value>
        <value>Java</value>
        <value>Maven</value>
    </set>
</property>
```

Spring automatically creates the `Set` object and injects it into the bean.

### Why Use a Set?

- Stores only **unique elements**
- Automatically ignores duplicate values
- Useful when duplicate data should not be allowed

---

## Advantages

- Prevents duplicate values
- Easy to configure through XML
- Promotes loose coupling
- Externalized configuration
- Easy to maintain

---

## Prerequisites

- Java 8+
- Maven
- Spring Framework
- Eclipse IDE

---

## How to Run

1. Clone the repository.

```bash
git clone https://github.com/your-username/spring-xml-set-injection.git
```

2. Import as a Maven project.

3. Update Maven dependencies.

4. Run:

```
App.java
```

---

## Future Enhancements

- List Injection
- Map Injection
- Properties Injection
- Constructor Injection
- Reference Collection Injection
- XML Autowiring

---

## License

This project is created for learning and educational purposes.
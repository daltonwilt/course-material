# 01 · Apex to Java
**Level 1** · **Topics:** JVM · types · Maven

**Budget:** 10 hours, one week.

You already know the classes, interfaces and collections. This week is about where Java looks like Apex but behaves differently, and what Salesforce was handling for you.

---

## Plan

| Hours | Work |
|---|---|
| 1 | Install JDK 25 (the current long-term support release) and IntelliJ; create the project |
| 2 | Write a small snippet for each row of the table in 1.1 |
| 2 | Retype the worked example, then break it on purpose |
| 4 | Do the exercise |
| 1 | Do the self-check and fix weak spots |

---

## Lessons

### 1.1 Same look, different behavior

| Topic | Apex | Java |
|---|---|---|
| Comparing strings | `==` compares text and ignores case | `==` checks for the same object; use `.equals()` |
| Numbers | `Integer` can be null | `int` can't be null; `Integer` can |
| Money | `Decimal` | `BigDecimal`, using methods such as `.add()` |
| Overriding | Needs `virtual` and `override` | Allowed unless `final`; add `@Override` |
| No access modifier | Private | Visible to the whole package |
| Exceptions | Never have to be declared | Checked ones must be caught or declared |
| Creating a list | `new List<String>()` | `new ArrayList<String>()`; `List` is only an interface |
| Case | Identifiers ignore case | `total` and `Total` are different names |

### 1.2 What the platform was doing for you
- **Static variables last.** In Apex they reset with each transaction. In Java they live as long as the class stays loaded, usually until the app stops, and all threads share them. Storing one user's data in a static field can leak it to another user.
- **There are no governor limits.** Nothing stops a runaway query or loop, so you set your own timeouts and limits.
- **There is no built-in database.** SOQL and DML are replaced by a driver and libraries (nodes [5](../05-sql-and-postgres/README.md) and [6](../06-spring-boot/README.md)).
- **You build and run the code.** Maven downloads libraries, compiles and packages your code. The JVM then runs the resulting bytecode.

### 1.3 Worked example

This totals expenses by category:

```java
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

record Expense(String category, BigDecimal amount) {
    Expense {
        if (category == null || category.isBlank())
            throw new IllegalArgumentException("category is required");
        if (amount == null || amount.signum() < 0)
            throw new IllegalArgumentException("amount must be zero or more");
    }
}

public class ExpenseReport {
    static Map<String, BigDecimal> totals(List<Expense> expenses) {
        Map<String, BigDecimal> totals = new HashMap<>();
        for (Expense e : expenses) {
            totals.merge(e.category(), e.amount(), BigDecimal::add);
        }
        return totals;
    }

    public static void main(String[] args) {
        var expenses = List.of(
            new Expense("hosting", new BigDecimal("20.00")),
            new Expense("hosting", new BigDecimal("5.50")),
            new Expense("design", new BigDecimal("40.00")));
        System.out.println(totals(expenses));
    }
}
```

- `record` is a compact, read-only data class. It generates the constructor, accessors, `equals` and `hashCode`.
- `merge` replaces the Apex pattern of `containsKey`, then `get`, then `put`.
- `new BigDecimal("20.00")` takes a string because `new BigDecimal(0.1)` carries over the floating-point error.

---

## Exercise: start your product

Create a Maven project and model one core part of your app, without a database or framework:

- [ ] Write two or three records or classes that validate their input.
- [ ] Define a repository interface with `save`, `findById` and `findAll`.
- [ ] Implement it with a `HashMap`, returning `Optional` from `findById`.
- [ ] Write a service class that takes the repository through its constructor and applies one real business rule.
- [ ] Run it from `main`, including one case that fails validation.

Keep this code. You'll swap the `HashMap` for Postgres and Spring later.

---

## Self-check

Answer these without looking back:

1. `Integer a = 1000, b = 1000;` Why is `a == b` normally false?
2. What happens when you run `Integer x = null; int y = x;`?
3. Why is a static `currentUser` field dangerous on a Java server?
4. Is `new BigDecimal("1.0").equals(new BigDecimal("1.00"))` true?
5. Why should the service depend on the repository interface rather than the `HashMap` version?

## Done when
- You can answer all five self-check questions aloud.
- Your exercise runs from the command line.
- You can explain what happens between `.java` source and a running program.

## Notes

---
[Roadmap](../README.md) · [02 · Modern Java](../02-modern-java/README.md) →

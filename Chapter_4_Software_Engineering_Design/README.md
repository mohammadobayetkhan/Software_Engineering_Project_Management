<div align="center">

# 🧠 Software Design: Developing Questions

### OBE-Based · BNQF Aligned · Bloom's Taxonomy (Cognitive Domain)

![Marks](https://img.shields.io/badge/Full%20Marks-40-blue)
![Time](https://img.shields.io/badge/Time-1%20Hour-green)
![Questions](https://img.shields.io/badge/Questions-8-orange)
![CO](https://img.shields.io/badge/COs-5-purple)
![Bloom](https://img.shields.io/badge/Bloom-C1%20%7C%20C2-red)

*One topic. One question. One clear outcome.* ✨

</div>

---

## 📑 Table of Contents

1. [🗺️ Question–Topic–CO Mapping](#️-questiontopicco-mapping)
2. [📝 Question Paper](#-question-paper)
3. Answers
   - [Q1 Design Process](#q1-design-process-4-marks)
   - [Q2 Coupling & Cohesion](#q2-coupling--cohesion-6-marks)
   - [Q3 CK Metrics](#q3-ck-metrics-5-marks)
   - [Q4 LCOM Family](#q4-lcom-family-5-marks)
   - [Q5 Architectural Styles](#q5-architectural-styles-5-marks)
   - [Q6 GoF Patterns](#q6-gof-patterns-5-marks)
   - [Q7 Strategy Pattern](#q7-strategy-pattern-5-marks)
   - [Q8 MVC & Controllers](#q8-mvc--controllers-5-marks)
4. [⏱️ Time Plan](#️-time-plan)
5. [👤 Author](#-author)

---

## 🗺️ Question–Topic–CO Mapping

| Q | Topic | Marks | CO | Bloom |
|:-:|---|:-:|:-:|:-:|
| 1 | Design process | 4 | CO1 | C1 |
| 2 | Coupling & Cohesion | 6 | CO1 | C2 |
| 3 | CK metrics | 5 | CO2 | C1 |
| 4 | LCOM family | 5 | CO2 | C1 |
| 5 | Architectural styles | 5 | CO3 | C2 |
| 6 | GoF patterns & classification | 5 | CO4 | C1 |
| 7 | Strategy pattern | 5 | CO4 | C2 |
| 8 | MVC & Controllers | 5 | CO5 | C2 |
| | **Total** | **40** | 5 COs | C1: 19, C2: 21 |

---

## 📝 Question Paper

> **Full Marks: 40 · Time: 1 Hour · Answer all questions**

**Q1.** Define software design. Name the two basic steps of the design process and state the outcome of the process, with the reason for recording decision rationale. **[4, CO1, C1]**

**Q2.** Explain coupling and cohesion. Why is a good design called "low coupling, high cohesion"? Give a short example of a good and a bad split of a component. **[6, CO1, C2]**

**Q3.** Define the CK metrics CBO, WMC, RFC, DIT and NOC with their formulas. **[5, CO2, C1]**

**Q4.** Define LCOM (using the sets P and Q), LCOM2 and LCOM3 with their formulas. State which values are best and worst. **[5, CO2, C1]**

**Q5.** Define software architecture. Explain any three architectural styles (layered, event-based, MVC, blackboard, pipes and filters) with one example each. **[5, CO3, C2]**

**Q6.** What is a design pattern? Name the three GoF categories and list at least three patterns under each. **[5, CO4, C1]**

**Q7.** Explain the Strategy pattern: its intent, structure (Strategy, ConcreteStrategy, Context), benefits and liabilities. **[5, CO4, C2]**

**Q8.** Explain the roles of Model, View and Controller in MVC. Differentiate Page Controller from Front Controller and say when each works best. **[5, CO5, C2]**

---

### Q1. Design Process (4 marks)

**🔹 Definition**
Software design is the process of defining the **architecture, components, interfaces and other characteristics** of a system so that it satisfies the requirements. It turns the *what* (requirements) into the *how* (a solution that can be built).

**🔹 Two basic steps of the design process**

| Step | Also called | What happens |
|---|---|---|
| 1️⃣ **Architectural design** | High-level design | Decide the overall structure: major components and how they relate and communicate |
| 2️⃣ **Detailed design** | Low-level design | Decide the internals of each component: classes, data structures, algorithms, interfaces |

**🔹 Outcome**
The outcome is a set of **design models and documents**, usually a **Software Design Description (SDD)**. This is the input for coding and testing.

**🔹 Why record decision rationale?**
- 🧭 Future maintainers can see **why** a choice was made, not only what was chosen.
- 🔁 It avoids re-arguing old decisions.
- ⚖️ It records the **trade-offs** and alternatives that were rejected.
- 🛠️ It makes later change safer, because the effect of a change on earlier decisions is visible.

---

### Q2. Coupling & Cohesion (6 marks)

**🔗 Coupling** is the degree of **dependence between modules**. If one module changes, how much do other modules have to change?

**🧲 Cohesion** is the degree to which the **elements inside one module belong together** and work toward a single purpose.

| | Coupling | Cohesion |
|---|---|---|
| Looks at | Between modules | Inside a module |
| Goal | **Low** (loose) | **High** (strong) |
| Bad example | Module reads another module's internal data | A `Utils` class with unrelated methods |
| Good example | Modules talk through small interfaces | A class that only handles invoice calculation |

**🔹 Why "low coupling, high cohesion"?**
- With **low coupling**, a change stays local, so modules can be understood, tested, reused and replaced on their own.
- With **high cohesion**, each module has one clear job, so it is easy to understand, name and maintain.
- Together they give a design that is **easier to change, test and reuse**, with fewer ripple effects.

**🔹 Example: a student management system**

```
❌ BAD split                         ✅ GOOD split
┌───────────────────────┐            ┌────────────┐  ┌────────────┐  ┌────────────┐
│ StudentManager        │            │ StudentRepo│  │ FeeService │  │ ReportView │
│  - saves to database  │            │ (data)     │  │ (fees)     │  │ (output)   │
│  - calculates fees    │            └─────┬──────┘  └─────┬──────┘  └─────┬──────┘
│  - prints reports     │                  └─── small interfaces ──────────┘
│  - sends emails       │            Each does one job; changing the report format
└───────────────────────┘            does not touch the database or fee code.
 Low cohesion, and every change
 touches this one class.
```

---

### Q3. CK Metrics (5 marks)

The **Chidamber and Kemerer (CK) suite** measures object-oriented design.

| Metric | Full name | Definition | Formula |
|:-:|---|---|---|
| **CBO** | Coupling Between Objects | Number of other classes to which a class is coupled (it uses their methods or variables, or they use its) | `CBO(C) = \|{ classes coupled with C }\|` |
| **WMC** | Weighted Methods per Class | Sum of the complexities of all methods in the class | `WMC = Σ cᵢ` for i = 1..n (if every cᵢ = 1, WMC is the number of methods) |
| **RFC** | Response For a Class | Size of the set of methods that can run in response to a message to an object of the class | `RFC = \|RS\|`, where `RS = {M} ∪ (∪ Rᵢ)`; M = methods of the class, Rᵢ = methods called by method i |
| **DIT** | Depth of Inheritance Tree | Length of the longest path from the class up to the root of the inheritance tree | `DIT = max path length to root` (root = 0) |
| **NOC** | Number of Children | Number of **immediate** subclasses of a class | `NOC = \|{ direct subclasses }\|` |

**🔹 Reading the values**
- 📈 High **CBO**, **RFC** or **WMC** means more complexity and a harder-to-test class.
- 🌳 High **DIT** means more inherited behavior, which is harder to predict.
- 👶 High **NOC** means wide reuse, but a change to the parent affects many classes.

---

### Q4. LCOM Family (5 marks)

**LCOM** (Lack of Cohesion of Methods) measures how **un-related** the methods of a class are. It looks at which **instance variables** each method uses.

**🔹 LCOM (original CK definition)**
Let `Iⱼ` be the set of instance variables used by method `Mⱼ`. Define two sets of method pairs:

- `P = { (Iᵢ, Iⱼ) | Iᵢ ∩ Iⱼ = ∅ }` — pairs that share **no** variable
- `Q = { (Iᵢ, Iⱼ) | Iᵢ ∩ Iⱼ ≠ ∅ }` — pairs that share **at least one** variable

```
LCOM = |P| − |Q|     if |P| > |Q|
LCOM = 0             otherwise
```

**🔹 LCOM2**
Let `m` = number of methods, `a` = number of attributes, and `μ(Aⱼ)` = number of methods that access attribute `Aⱼ`.

```
LCOM2 = 1 − ( Σ μ(Aⱼ) ) / ( m × a )
```

**🔹 LCOM3 (Henderson-Sellers)**

```
LCOM3 = ( m − (1/a) × Σ μ(Aⱼ) ) / ( m − 1 )
```

**🔹 Best and worst values**

| Metric | ✅ Best (high cohesion) | ❌ Worst (low cohesion) |
|---|---|---|
| **LCOM** | **0** (|P| ≤ |Q|) | A large value; many method pairs share no variable |
| **LCOM2** | **0** (every method uses every attribute) | Close to **1** |
| **LCOM3** | **0** (every method uses every attribute) | **1** means each attribute is used by only one method; values **above 1** (up to 2) mean some attributes are not used at all |

**💡 Meaning:** a high LCOM suggests the class does several unrelated jobs and should be **split** into smaller classes.

---

### Q5. Architectural Styles (5 marks)

**🏛️ Software architecture** is the **fundamental structure of a system**: its major components, the relationships among them, and the principles that guide their design and evolution. It is the highest-level design and shapes quality attributes such as performance, security and maintainability.

**Three styles explained**

**1️⃣ Layered style**
The system is split into **layers**; each layer uses only the layer directly below it.

```
┌───────────────────┐
│ Presentation      │  ← UI
├───────────────────┤
│ Business logic    │  ← rules
├───────────────────┤
│ Data access       │  ← database
└───────────────────┘
```

- ✅ Good for: separation of concerns, replacing one layer without touching the others.
- 📌 **Example:** the OSI network model, or a typical three-tier web application.

**2️⃣ MVC (Model-View-Controller)**
Separates **data (Model)**, **display (View)** and **input handling (Controller)**.

- ✅ Good for: several views of the same data, parallel UI and logic work.
- 📌 **Example:** web frameworks such as Spring MVC, Django (MTV) or Laravel.

**3️⃣ Pipes and Filters**
Data flows through a chain of **filters**; each filter transforms its input and passes it on through a **pipe**.

```
 input ─▶ [Filter A] ─▶ [Filter B] ─▶ [Filter C] ─▶ output
```

- ✅ Good for: data processing, reusable and re-orderable steps.
- 📌 **Example:** Unix commands such as `cat log.txt | grep ERROR | sort`, or a compiler (lexer → parser → code generator).

*(Other styles, for reference: **Event-based** — components communicate by announcing and reacting to events, e.g. a GUI event system; **Blackboard** — independent specialists read and write a shared data store to solve a problem together, e.g. speech recognition.)*

---

### Q6. GoF Patterns (5 marks)

**🧩 Design pattern:** a **general, reusable solution** to a commonly occurring problem in software design within a given context. It is a template for solving the problem, not finished code.

The **Gang of Four (GoF)** catalog has **23 patterns** in **three categories**:

| Category | Concern | Patterns |
|---|---|---|
| 🏭 **Creational** | How objects are **created** | Singleton, Factory Method, Abstract Factory, Builder, Prototype |
| 🧱 **Structural** | How classes and objects are **composed** | Adapter, Bridge, Composite, Decorator, Facade, Flyweight, Proxy |
| 🎭 **Behavioral** | How objects **interact and share responsibility** | Strategy, Observer, Command, Iterator, State, Template Method, Visitor, Mediator, Memento, Chain of Responsibility, Interpreter |

**💡 Quick memory aid**
- Creational = *making* objects
- Structural = *assembling* objects
- Behavioral = *objects talking* to each other

---

### Q7. Strategy Pattern (5 marks)

**🎯 Intent**
Define a **family of algorithms**, encapsulate each one, and make them **interchangeable**. Strategy lets the algorithm vary **independently** of the clients that use it.

**🧱 Structure**

```
 ┌──────────────────┐   has-a    ┌───────────────────────┐
 │     Context      │──────────▶ │  «interface» Strategy │
 │------------------│            │-----------------------│
 │ - strategy       │            │ + execute(data)       │
 │ + setStrategy()  │            └───────────▲───────────┘
 │ + doWork()       │                        │ implements
 └──────────────────┘             ┌──────────┴───────────┐
                         ┌────────┴─────────┐  ┌─────────┴────────┐
                         │ ConcreteStrategyA│  │ ConcreteStrategyB│
                         │ + execute(data)  │  │ + execute(data)  │
                         └──────────────────┘  └──────────────────┘
```

| Participant | Role |
|---|---|
| **Strategy** | Common interface for all algorithms |
| **ConcreteStrategy** | Implements one specific algorithm |
| **Context** | Holds a reference to a Strategy and calls it; configured with a ConcreteStrategy |

**💻 Short example**

```java
interface PaymentStrategy { void pay(int amount); }

class CardPayment implements PaymentStrategy {
    public void pay(int amount) { System.out.println("Card: " + amount); }
}
class MobilePayment implements PaymentStrategy {
    public void pay(int amount) { System.out.println("Mobile: " + amount); }
}

class Cart {                                  // Context
    private PaymentStrategy strategy;
    void setStrategy(PaymentStrategy s) { strategy = s; }
    void checkout(int amount) { strategy.pay(amount); }
}
```

**✅ Benefits**
- Families of related algorithms can be reused.
- An alternative to **subclassing** the context.
- Removes long `if/else` or `switch` chains.
- The algorithm can be **switched at run time**.
- Follows the **Open/Closed Principle**: add new strategies without changing the context.

**⚠️ Liabilities**
- Clients must **know the differences** between strategies to choose one.
- **Communication overhead** between Strategy and Context (data may be passed that some strategies do not need).
- **More objects** in the system.

---

### Q8. MVC & Controllers (5 marks)

**🧭 Roles in MVC**

| Part | Role |
|---|---|
| 🗃️ **Model** | Holds the **data and business rules**; notifies the view when its state changes |
| 🖥️ **View** | **Displays** the model's data to the user; contains no business logic |
| 🎮 **Controller** | Receives **user input**, updates the model and chooses the view |

```
        user input
  User ─────────────▶ Controller
   ▲                     │ updates
   │ sees                ▼
  View ◀──────────────  Model
        reads state
```

**⚖️ Page Controller vs Front Controller**

| Point | 📄 Page Controller | 🚪 Front Controller |
|---|---|---|
| **Idea** | **One controller per page or action** | **One single handler** for **all** requests |
| **Flow** | Request goes straight to the controller for that page | Request goes to the front controller, which **dispatches** to a command/handler |
| **Common logic** (security, logging, i18n) | Often **repeated** in each controller | **Centralized** in one place |
| **Complexity** | Simple, easy to build | More setup and more moving parts |
| **Example** | Classic JSP/ASP.NET page scripts | Spring `DispatcherServlet`, Struts action servlet |

**🏆 When each works best**
- 📄 **Page Controller:** small or simple sites where each page has its own straightforward logic.
- 🚪 **Front Controller:** larger or more complex applications that need **shared behavior** for every request (authentication, logging, routing) and a **single entry point**.

---

## ⏱️ Time Plan

| Q | Marks | Suggested time |
|:-:|:-:|:-:|
| 1 | 4 | 5 min |
| 2 | 6 | 9 min |
| 3 | 5 | 7 min |
| 4 | 5 | 8 min |
| 5 | 5 | 8 min |
| 6 | 5 | 6 min |
| 7 | 5 | 8 min |
| 8 | 5 | 8 min |
| | **40** | **≈ 60 min** |

---

## 👤 Author

<div align="center">

**Submitted By**

Name: `YOUR NAME`
ID: `YOUR ID`
Session: `YOUR SESSION`
Department of ICT, MBSTU

**Supervised By**

Dr. Ziaur Rahman
Professor, Department of ICT, MBSTU

⭐ *If this helped you, give the repo a star!* ⭐

</div>

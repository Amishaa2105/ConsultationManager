This file fulfills the requirement to explain your tech stack, architecture, and engineering decisions.
```markdown
# Project Engineering Notes

### Tech Stack
- Language: Java 8+ (Core Utilities)
- Interface: Command Line Interface (CLI)

### Architectural Decisions
- Used the **Object-Oriented Programming (OOP)** paradigm to cleanly isolate data structures (`Consultation.java`) from application processing logic (`Manager.java`).
- Leveraged an **ArrayList** for fast, reliable data storage without introducing heavy dependencies or installation errors on external database systems.
- Handled potential user entry failures gracefully by applying `.equalsIgnoreCase()` processing logic during database searches to guarantee case-insensitive keyword match safety.
- **UI Choice:** Opted for a Command Line Interface (CLI) to prioritize robust data-handling logic, absolute error prevention, and clean architecture under a strict 48-hour development window.
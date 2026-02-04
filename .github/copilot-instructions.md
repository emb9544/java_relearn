# Copilot Instructions for java_relearn

## Project Overview
This is a Java learning repository organized by daily topics. The structure uses `day_1/`, `day_2/`, `day_3/` folders to compartmentalize lessons. This is a beginner-focused learning project, not production code.

## Code Structure & Conventions

### File Organization
- **Location**: `/learn/day_N/` directories contain daily Java lessons
- **Naming**: Files use snake_case (e.g., `day1_variables.java`) with class names matching file names in snake_case
- **Example**: `day1_variables.java` defines `public class day1_variables`
- **Packages**: Each day folder uses a matching package declaration (e.g., `day_1/` files use `package day_1;`)

### Class Structure Patterns
- Most classes follow basic demonstration patterns without strict architectural patterns
- Main entry points often use `public static void main(String[] args)` for quick execution
- Example in `day1_java.java`: Simple main method with `System.out.println()` statements demonstrating output

### Current Issues & Guidance for Fixes
1. **Syntax Errors**: `day1_variables.java` contains code outside any method - statements like `int age = 30;` and `System.out.println(age);` are placed directly in the class body
   - **Fix**: Wrap all executable code in a `main()` method or constructor
   - **Pattern to follow**: See `day1_java.java` for proper method structure

2. **Package Declarations**: Some files declare packages (e.g., `package day1;`) - ensure consistency across day folders

## Development Workflows

### Compilation & Execution (macOS/zsh)
```bash
# Compile a single file
javac learn/day_1/day1_java.java

# Run a compiled class (use package + class name)
java -cp learn day_1.day1_java

# Compile entire directory
javac learn/day_1/*.java
```

### IntelliJ/VSCode Setup Tips
- Open the workspace root: `/Users/ediliabueno/Downloads/java_relearn/`
- Set Java SDK to a recent version (11+)
- Mark `learn/` as a source root for proper compilation

## AI Agent Guidance

### When Assisting with New Lesson Files
1. Maintain the daily folder structure (`day_N/`)
2. Use snake_case for file and class names
3. Ensure all executable code is wrapped in `main()` methods
4. Add inline comments explaining concepts (see `day1_java.java` for style: `/* comment about \n */`)

### When Fixing Existing Code
- Flag misplaced statements outside methods (as in `day1_variables.java`)
- Suggest minimal changes to get code compilable and runnable
- Preserve comments as they serve educational purposes

### When Creating New Lessons
- Keep demonstrations simple and focused on single concepts
- Include brief inline comments explaining Java concepts
- Avoid complex patterns - prioritize clarity for learning

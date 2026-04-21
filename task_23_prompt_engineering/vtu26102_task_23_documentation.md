# Task 23: Prompt Engineering
**Aim:** Understand and apply prompt engineering techniques for effective AI interaction.

## What is Prompt Engineering?
Prompt engineering is the practice of designing and refining inputs (prompts) to AI language models to get accurate, relevant, and useful outputs.

## Core Techniques

### 1. Zero-Shot Prompting
No examples provided — model uses its training knowledge.
```
Prompt: "Translate 'Hello World' to French."
Output: "Bonjour le Monde"
```

### 2. Few-Shot Prompting
Provide examples to guide the model's response format.
```
Prompt:
  Input: "happy" → Sentiment: Positive
  Input: "terrible" → Sentiment: Negative
  Input: "okay" → Sentiment: ?
Output: Neutral
```

### 3. Chain-of-Thought (CoT)
Ask the model to reason step by step.
```
Prompt: "Solve: If a train travels 60 km/h for 2 hours, how far does it go? Think step by step."
Output: Speed = 60 km/h, Time = 2h, Distance = 60 × 2 = 120 km
```

### 4. Role Prompting
Assign a persona to the model.
```
Prompt: "You are a senior Java developer. Review this code and suggest improvements: [code]"
```

### 5. Instruction Prompting
Give explicit, structured instructions.
```
Prompt: "List 5 Spring Boot best practices. Format as a numbered list. Be concise."
```

## Prompt Structure Template
```
[Role] You are a [role/persona].
[Context] Given [background information].
[Task] Your task is to [specific action].
[Format] Respond in [format: JSON/list/paragraph].
[Constraints] Keep it under [word limit]. Avoid [restrictions].
```

## Example: Code Generation Prompt
```
You are an expert Java developer.
Given a Spring Boot REST API for student management,
write a service method that retrieves students by branch and semester,
sorted by name ascending.
Return only the Java method with comments. No explanation needed.
```

## Best Practices
- Be specific and unambiguous
- Provide context and constraints
- Use examples for complex tasks
- Iterate and refine prompts
- Test with edge cases

---
name: project-architecture
description: Core architectural facts about the blog-api Spring Boot project — constraints that must inform all suggestions
metadata:
  type: project
---

Spring Boot 4 REST API with a single controller (`BlogController.java`). No database — all state lives in a static `List<String>` in `BlogController`. Posts stored as raw `"title:content"` strings; list index is the post ID. State resets on every restart.

**Why:** Intentionally minimal starter project for bug-fixing and code-quality exercises.

**How to apply:** Never suggest adding a database, ORM, or domain model unless explicitly requested. Suggestions must stay within the in-memory list architecture. Any thread-safety improvements must also avoid requiring infrastructure changes (e.g., use `Collections.synchronizedList` or `CopyOnWriteArrayList` rather than a DB-backed solution).

Known intentional bugs (do not auto-fix — they are exercises):
1. No title validation on `createPost`
2. `GET /api/posts/{id}` crashes with `IndexOutOfBoundsException` on invalid index
3. `DELETE /api/posts/{id}` crashes the same way
4. `/total` uses string `+=` producing `"100200300"` instead of `600`

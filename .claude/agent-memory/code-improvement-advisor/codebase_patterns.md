---
name: codebase-patterns
description: Recurring anti-patterns and style observations found in BlogController.java during first full review (2026-08-15)
metadata:
  type: project
---

Patterns observed in BlogController.java during initial review:

**Anti-patterns found:**
- Mutable `static` field (`private static List<String> posts`) on a Spring singleton bean — race condition in multi-threaded server
- Inconsistent return types: `createPost` returns `ResponseEntity<String>`, but `getPost`, `deletePost`, `validateContent` return raw `String` — no HTTP status control on the latter
- `deletePost` and `getPost` return raw `String` rather than `ResponseEntity`, so callers get HTTP 200 even when nothing was found or an error occurred
- `getTotalWordCount` method body is not indented with the rest of the class (formatting inconsistency at line 50)
- No Javadoc or inline comments on any public endpoint method
- `validateContent` does not guard against null `content` param — NPE if param is omitted
- `createPost` returns HTTP 200 on success — should return 201 Created with a `Location` header or at minimum a 201 status
- `deletePost` returns HTTP 200 with body `"Deleted"` — should return 204 No Content (REST convention)
- `getAllPosts` exposes the raw internal mutable list reference directly — callers could theoretically mutate state via the returned reference; should return an unmodifiable copy
- The `wordCounts` list in `getTotalWordCount` is a hardcoded stub — no real word counting logic

**Style observations:**
- Wildcard import `org.springframework.web.bind.annotation.*` used — acceptable for Spring controllers but notable
- No `@RequestParam(required = false)` annotations — missing params cause Spring to return 400 automatically, but there is no explicit documentation or custom error message for missing params on `validateContent`

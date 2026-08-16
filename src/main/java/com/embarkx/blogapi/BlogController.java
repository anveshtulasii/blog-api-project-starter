package com.embarkx.blogapi;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class BlogController {

    private static List<String> posts = new ArrayList<>();

    @PostMapping
    public ResponseEntity<String> createPost(@RequestParam String title, @RequestParam String content) {
        if (title == null || title.isBlank()) {
            return ResponseEntity.badRequest().body("Title must not be empty");
        }
        if (content == null || content.isBlank()) {
            return ResponseEntity.badRequest().body("Content must not be empty");
        }
        posts.add(title + ":" + content);
        return ResponseEntity.ok("Post created");
    }

    @GetMapping
    public ResponseEntity<?> getAllPosts() {
        if (posts.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getPost(@PathVariable int id) {
        if (id < 0 || id >= posts.size()) {
            return ResponseEntity.badRequest().body("Invalid post ID: " + id);
        }
        return ResponseEntity.ok(posts.get(id));
    }

    @PostMapping("/validate")
    public String validateContent(@RequestParam String content) {
        if (content.length() > 5000) {
            return "Too long";
        }
        return "OK";
    }

    @DeleteMapping("/{id}")
    public String deletePost(@PathVariable int id) {
        posts.remove(id);
        return "Deleted";
    }

@GetMapping("/total")
public String getTotalWordCount() {
    List<String> wordCounts = List.of("100", "200", "300");
    String total = "";
    for (String count : wordCounts) {
        total += count;
    }
    return "Total words: " + total;
}
}
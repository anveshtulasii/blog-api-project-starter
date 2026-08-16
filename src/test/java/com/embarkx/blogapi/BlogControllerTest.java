package com.embarkx.blogapi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BlogControllerTest {

    private BlogController controller;

    @BeforeEach
    void setUp() throws Exception {
        controller = new BlogController();
        // Reset the static list between tests
        Field posts = BlogController.class.getDeclaredField("posts");
        posts.setAccessible(true);
        posts.set(null, new ArrayList<>());
    }

    @Test
    void getAllPosts_returnsEmptyList_whenNoPosts() {
        ResponseEntity<List<String>> response = controller.getAllPosts();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    void getAllPosts_returnsPosts_whenPostsExist() {
        controller.createPost("title", "content");
        ResponseEntity<List<String>> response = controller.getAllPosts();
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void getPost_returnsPost_forValidId() {
        controller.createPost("hello", "world");
        ResponseEntity<String> response = controller.getPost(0);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("hello:world", response.getBody());
    }

    @Test
    void getPost_returns404_forOutOfBoundsId() {
        ResponseEntity<String> response = controller.getPost(999);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertTrue(response.getBody().contains("999"));
    }

    @Test
    void getPost_returns404_forNegativeId() {
        ResponseEntity<String> response = controller.getPost(-1);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}

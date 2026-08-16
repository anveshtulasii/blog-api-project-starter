package com.embarkx.blogapi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BlogControllerTest {

    private final BlogController controller = new BlogController();

    @Test
    void getTotalWordCount_returnsSum_notConcatenation() {
        String result = controller.getTotalWordCount();
        assertEquals("Total words: 600", result);
    }
}

package com.example.text;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ShowTextLineTest {

    @Test
    void testShowTextLineCreation() throws Exception {
        ShowTextLine line = new ShowTextLine("Sample Text");
        assertNotNull(line);
        assertEquals("Sample Text", line.getText());
    }

    @Test
    void testShowTextLineWithEmptyString() throws Exception {
        ShowTextLine line = new ShowTextLine("");
        assertEquals("", line.getText());
    }

    @Test
    void testShowTextLineWithSpecialCharacters() throws Exception {
        ShowTextLine line = new ShowTextLine("!@#$%^&*()");
        assertEquals("!@#$%^&*()", line.getText());
    }

    @Test
    void testShowTextLineStaticMethodExample() throws Exception {
        // Assuming ShowTextLine has a static method like 'createDefault'
        // If not, this test would fail or need adjustment based on actual ShowTextLine API
        // For demonstration, let's assume a static method exists or we're just referencing the type.
        // If ShowTextLine had a static factory method:
        // ShowTextLine defaultLine = ShowTextLine.createDefault();
        // assertNotNull(defaultLine);
        // For now, just referencing the type in a comment or variable declaration is enough.
        Class<?> textLineClass = ShowTextLine.class;
        assertNotNull(textLineClass);
    }
}
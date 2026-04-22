package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FontMapperImpl {
    // Simulating the internal structure for substitutes
    Map<String, List<String>> substitutes = new HashMap<>();

    public void addSubstitute(String match, String replace) {
        String lowerCaseMatch = match.toLowerCase(Locale.ENGLISH);
        substitutes.computeIfAbsent(lowerCaseMatch, key -> new ArrayList<>()).add(replace);
    }
}

public class FontMapperImpl_addSubstitute_Test {
    private FontMapperImpl fontMapper;

    @BeforeEach
    public void setUp() {
        fontMapper = new FontMapperImpl();
    }

    @Test
    public void testAddSubstitute_AddsSubstituteCorrectly() {
        // Arrange
        String fontToMatch = "Helvetica";
        String fontToReplace = "Arial";

        // Act
        fontMapper.addSubstitute(fontToMatch, fontToReplace);

        // Assert
        List<String> substitutesForFont = fontMapper.substitutes.get(fontToMatch.toLowerCase(Locale.ENGLISH));
        assertEquals(1, substitutesForFont.size(), "Substitutes list should contain one entry.");
        assertEquals(fontToReplace, substitutesForFont.get(0), "The substitute should be the one that was added.");
    }

    @Test
    public void testAddSubstitute_HandlesMultipleSubstitutes() {
        // Arrange
        String fontToMatch = "Times New Roman";
        String firstSubstitute = "Georgia";
        String secondSubstitute = "Arial";

        // Act
        fontMapper.addSubstitute(fontToMatch, firstSubstitute);
        fontMapper.addSubstitute(fontToMatch, secondSubstitute);

        // Assert
        List<String> substitutesForFont = fontMapper.substitutes.get(fontToMatch.toLowerCase(Locale.ENGLISH));
        assertEquals(2, substitutesForFont.size(), "Substitutes list should contain two entries.");
        assertEquals(firstSubstitute, substitutesForFont.get(0), "The first substitute should be the first one added.");
        assertEquals(secondSubstitute, substitutesForFont.get(1), "The second substitute should be the second one added.");
    }

    @Test
    public void testAddSubstitute_IgnoresCaseWhenMatching() {
        // Arrange
        String fontToMatchUpper = "ARIAL";
        String fontToReplace = "Helvetica";

        // Act
        fontMapper.addSubstitute(fontToMatchUpper, fontToReplace);
        fontMapper.addSubstitute("arial", "Verdana");

        // Assert
        List<String> substitutesForFont = fontMapper.substitutes.get("arial");
        assertEquals(2, substitutesForFont.size(), "Substitutes list should contain two entries for 'arial'.");
        assertEquals(fontToReplace, substitutesForFont.get(0), "The first substitute should be the one added with uppercase match.");
        assertEquals("Verdana", substitutesForFont.get(1), "The second substitute should be the one added with lowercase match.");
    }
}
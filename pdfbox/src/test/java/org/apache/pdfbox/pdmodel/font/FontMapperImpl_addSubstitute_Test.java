package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FontMapperImpl_addSubstitute_Test {

    @Test
    public void addSubstitute_newFont_addsToList() throws Exception {
        // Scenario: Verifies that adding a substitute for a font that has no existing substitutes correctly creates a new entry in the internal map and adds the replacement.
        // Covers branches: Branch 1
        // Setup:
        FontMapperImpl instance = new FontMapperImpl();
        String match = "FontA";
        String replace = "ReplacementA";
        // Method calls:
        instance.addSubstitute(match, replace);
        // Assertions:
        // ASSUMPTION: A public method `getSubstitutesForMatch(String)` exists on FontMapperImpl for testing purposes,
        // which returns the List<String> associated with the given (lowercase) font name.
        List<String> expectedList = new ArrayList<>();
        expectedList.add("ReplacementA");
        List<String> actualList = instance.getSubstitutesForMatch("fonta");
        Assertions.assertEquals(expectedList, actualList);
    }

    @Test
    public void addSubstitute_existingFont_addsToExistingList() throws Exception {
        // Scenario: Verifies that adding a substitute for an already mapped font correctly appends the new replacement to the existing list of substitutes.
        // Covers branches: Branch 2
        // Setup:
        FontMapperImpl instance = new FontMapperImpl();
        String match1 = "FontA";
        String replace1 = "ReplacementA";
        instance.addSubstitute(match1, replace1); // Pre-populate the map
        String match2 = "FontA";
        String replace2 = "ReplacementB";
        // Method calls:
        instance.addSubstitute(match2, replace2);
        // Assertions:
        // ASSUMPTION: A public method `getSubstitutesForMatch(String)` exists on FontMapperImpl for testing purposes.
        List<String> expectedList = new ArrayList<>();
        expectedList.add("ReplacementA");
        expectedList.add("ReplacementB");
        List<String> actualList = instance.getSubstitutesForMatch("fonta");
        Assertions.assertEquals(expectedList, actualList);
    }

    @Test
    public void addSubstitute_existingFontDifferentCase_addsToExistingList() throws Exception {
        // Scenario: Verifies that adding a substitute for an already mapped font using a different case for the match string correctly appends to the existing list, demonstrating case-insensitivity of the match key.
        // Covers branches: Branch 2
        // Setup:
        FontMapperImpl instance = new FontMapperImpl();
        String match1 = "FontA";
        String replace1 = "ReplacementA";
        instance.addSubstitute(match1, replace1); // Pre-populate the map
        String match2 = "fonta"; // Different case
        String replace2 = "ReplacementC";
        // Method calls:
        instance.addSubstitute(match2, replace2);
        // Assertions:
        // ASSUMPTION: A public method `getSubstitutesForMatch(String)` exists on FontMapperImpl for testing purposes.
        List<String> expectedList = new ArrayList<>();
        expectedList.add("ReplacementA");
        expectedList.add("ReplacementC");
        List<String> actualList = instance.getSubstitutesForMatch("fonta");
        Assertions.assertEquals(expectedList, actualList);
    }

    @Test
    public void addSubstitute_nullReplace_addsNullToList() throws Exception {
        // Scenario: Verifies that adding a null replacement string is allowed and correctly stored in the list of substitutes.
        // Covers branches: Branch 1
        // Setup:
        FontMapperImpl instance = new FontMapperImpl();
        String match = "FontB";
        String replace = (String) null;
        // Method calls:
        instance.addSubstitute(match, replace);
        // Assertions:
        // ASSUMPTION: A public method `getSubstitutesForMatch(String)` exists on FontMapperImpl for testing purposes.
        List<String> expectedList = new ArrayList<>();
        expectedList.add(null);
        List<String> actualList = instance.getSubstitutesForMatch("fontb");
        Assertions.assertEquals(expectedList, actualList);
    }

    @Test
    public void addSubstitute_nullMatch_throwsNullPointerException() {
        // Scenario: Verifies that calling `addSubstitute` with a null `match` parameter throws a `NullPointerException`.
        // Covers branches: Branch 3
        // Setup:
        FontMapperImpl instance = new FontMapperImpl();
        String match = (String) null;
        String replace = "ReplacementX";
        // Method calls:
        // No direct call, wrapped in assertThrows
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.addSubstitute(match, replace));
    }
}
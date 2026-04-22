package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PageLayout_fromString_Test {

    @Test
    void fromString_validInput_singlePage() throws Exception {
        // Scenario: Verifies that the method correctly parses a valid string corresponding to the first enum value.
        // Covers branches: Branch 1 (taken), Branch 2 (taken), Branch 3 (not-taken)
        // Setup: none
        // Method calls: PageLayout.fromString("SinglePage")
        PageLayout result = PageLayout.fromString("SinglePage");
        // Assertions: Assertions.assertEquals(PageLayout.SINGLE_PAGE, result)
        Assertions.assertEquals(PageLayout.SINGLE_PAGE, result);
    }

    @Test
    void fromString_validInput_twoColumnLeft() throws Exception {
        // Scenario: Verifies that the method correctly parses a valid string corresponding to an enum value in the middle of the list.
        // Covers branches: Branch 1 (not-taken for initial instances, taken for matching instance), Branch 2 (not-taken for initial instances, taken for matching instance), Branch 3 (not-taken)
        // Setup: none
        // Method calls: PageLayout.fromString("TwoColumnLeft")
        PageLayout result = PageLayout.fromString("TwoColumnLeft");
        // Assertions: Assertions.assertEquals(PageLayout.TWO_COLUMN_LEFT, result)
        Assertions.assertEquals(PageLayout.TWO_COLUMN_LEFT, result);
    }

    @Test
    void fromString_validInput_twoPageRight() throws Exception {
        // Scenario: Verifies that the method correctly parses a valid string corresponding to the last enum value.
        // Covers branches: Branch 1 (not-taken for preceding instances, taken for matching instance), Branch 2 (not-taken for preceding instances, taken for matching instance), Branch 3 (not-taken)
        // Setup: none
        // Method calls: PageLayout.fromString("TwoPageRight")
        PageLayout result = PageLayout.fromString("TwoPageRight");
        // Assertions: Assertions.assertEquals(PageLayout.TWO_PAGE_RIGHT, result)
        Assertions.assertEquals(PageLayout.TWO_PAGE_RIGHT, result);
    }

    @Test
    void fromString_invalidInput_noMatch() throws Exception {
        // Scenario: Verifies that the method throws IllegalArgumentException when the input string does not match any known PageLayout value.
        // Covers branches: Branch 1 (not-taken for all instances), Branch 2 (not-taken for all instances), Branch 3 (taken)
        // Setup: none
        // Method calls: PageLayout.fromString("InvalidLayout")
        // Assertions: Assertions.assertThrows(IllegalArgumentException.class, () -> PageLayout.fromString("InvalidLayout"))
        Assertions.assertThrows(IllegalArgumentException.class, () -> PageLayout.fromString("InvalidLayout"));
    }

    @Test
    void fromString_emptyString() throws Exception {
        // Scenario: Verifies that the method throws IllegalArgumentException when an empty string is provided as input.
        // Covers branches: Branch 1 (not-taken for all instances), Branch 2 (not-taken for all instances), Branch 3 (taken)
        // Setup: none
        // Method calls: PageLayout.fromString("")
        // Assertions: Assertions.assertThrows(IllegalArgumentException.class, () -> PageLayout.fromString(""))
        Assertions.assertThrows(IllegalArgumentException.class, () -> PageLayout.fromString(""));
    }

    @Test
    void fromString_nullInput() throws Exception {
        // Scenario: Verifies that the method throws IllegalArgumentException when null is provided as input.
        // Covers branches: Branch 1 (not-taken for all instances), Branch 2 (not-taken for all instances), Branch 3 (taken)
        // Setup: none
        // Method calls: PageLayout.fromString(null)
        // Assertions: Assertions.assertThrows(IllegalArgumentException.class, () -> PageLayout.fromString(null))
        Assertions.assertThrows(IllegalArgumentException.class, () -> PageLayout.fromString(null));
    }
}
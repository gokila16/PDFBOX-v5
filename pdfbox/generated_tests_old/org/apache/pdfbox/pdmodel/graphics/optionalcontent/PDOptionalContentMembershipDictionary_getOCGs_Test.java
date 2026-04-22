package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

public class PDOptionalContentMembershipDictionary_getOCGs_Test {

    private PDOptionalContentMembershipDictionary optionalContentMembershipDictionary;

    @BeforeEach
    public void setUp() {
        optionalContentMembershipDictionary = new PDOptionalContentMembershipDictionary();
    }

    @Test
    public void testGetOCGs_WithNoOCGs() {
        // Act
        List<PDPropertyList> ocgs = optionalContentMembershipDictionary.getOCGs();

        // Assert
        assertEquals(Collections.emptyList(), ocgs, "Expected no optional content groups.");
    }

    // Simplest possible test that compiles
    @Test
    public void testGetOCGs_Empty() {
        // Act
        List<PDPropertyList> ocgs = optionalContentMembershipDictionary.getOCGs();

        // Assert
        assertEquals(0, ocgs.size(), "Expected no optional content groups.");
    }
}
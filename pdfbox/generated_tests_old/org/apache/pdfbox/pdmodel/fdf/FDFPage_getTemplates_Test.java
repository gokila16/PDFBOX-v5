package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class FDFPage_getTemplates_Test {

    private FDFPage fdfPage;

    @BeforeEach
    void setUp() {
        fdfPage = new FDFPage();
    }

    @Test
    void testGetTemplates_ReturnsNull_WhenNoTemplatesPresent() {
        // Act: Call the method under test
        List<FDFTemplate> templates = fdfPage.getTemplates();

        // Assert: Verify that the result is null
        assertNull(templates, "Expected getTemplates to return null when no templates are present.");
    }

    @Test
    void testGetTemplates_ReturnsListOfTemplates_WhenTemplatesArePresent() {
        // Arrange: Create a mock FDFTemplate and add it to the FDFPage
        FDFTemplate mockTemplate1 = new FDFTemplate();
        FDFTemplate mockTemplate2 = new FDFTemplate();
        fdfPage.addTemplate(mockTemplate1);
        fdfPage.addTemplate(mockTemplate2);

        // Act: Call the method under test
        List<FDFTemplate> templates = fdfPage.getTemplates();

        // Assert: Verify that the result contains the expected number of templates
        assertEquals(2, templates.size(), "Expected getTemplates to return a list with 2 templates.");
    }

    // Additional test cases can be added here to cover more scenarios
}
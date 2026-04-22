package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessInputStream;

public class CMapManager_parseCMap_Test {

    @Test
    public void testParseCMap_NullInput_ReturnsNull() throws IOException {
        // Act: Call the method under test with null input
        CMap parsedCMap = CMapManager.parseCMap(null);

        // Assert: Verify that the returned CMap is null
        assertNull(parsedCMap, "Parsed CMap should be null when input is null");
    }

    @Test
    public void testParseCMap_EmptyInput_ReturnsNull() throws IOException {
        // Arrange: Create an empty CMap input stream
        ByteArrayInputStream inputStream = new ByteArrayInputStream(new byte[0]);
        RandomAccessRead randomAccessRead = new RandomAccessInputStream(inputStream);

        // Act: Call the method under test
        CMap parsedCMap = CMapManager.parseCMap(randomAccessRead);

        // Assert: Verify that the returned CMap is null for empty input
        assertNull(parsedCMap, "Parsed CMap should be null for empty input");
    }
}
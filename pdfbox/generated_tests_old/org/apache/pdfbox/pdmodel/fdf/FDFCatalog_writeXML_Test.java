package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import java.io.StringWriter;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class FDFCatalog_writeXML_Test {

    @Test
    public void testWriteXML() throws IOException {
        // Arrange
        FDFCatalog fdfCatalog = new FDFCatalog(); // Assuming FDFCatalog is the class containing writeXML
        StringWriter stringWriter = new StringWriter();

        // Act
        fdfCatalog.writeXML(stringWriter);
        
        // Assert
        String actualXML = stringWriter.toString();
        
        // Check that the output is not empty
        assertFalse(actualXML.isEmpty(), "The XML output should not be empty.");
    }
}
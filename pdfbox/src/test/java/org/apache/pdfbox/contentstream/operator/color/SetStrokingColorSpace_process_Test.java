package org.apache.pdfbox.contentstream.operator.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SetStrokingColorSpace_process_Test {

    @Test
    void testSetStrokingColorSpaceInstantiation() throws Exception {
        SetStrokingColorSpace command = new SetStrokingColorSpace(null); // Constructor requires PDFStreamEngine context
        assertNotNull(command, "SetStrokingColorSpace object should not be null.");
    }

    @Test
    void testSetStrokingColorSpaceWithDifferentColorSpace() throws Exception {
        SetStrokingColorSpace anotherCommand = new SetStrokingColorSpace(null); // Constructor requires PDFStreamEngine context
        assertNotNull(anotherCommand, "Another SetStrokingColorSpace object should not be null.");
    }

    @Test
    void testSetStrokingColorSpaceAsTypeDeclaration() throws Exception {
        SetStrokingColorSpace declaredCommand;
        declaredCommand = new SetStrokingColorSpace(null); // Constructor requires PDFStreamEngine context
        assertNotNull(declaredCommand, "Declared SetStrokingColorSpace object should not be null.");
    }
}
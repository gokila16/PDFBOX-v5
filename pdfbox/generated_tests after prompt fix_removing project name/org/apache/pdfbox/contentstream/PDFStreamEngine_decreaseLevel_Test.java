package org.apache.pdfbox.contentstream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.util.Matrix; // Corrected line

public class PDFStreamEngine_decreaseLevel_Test {

    private TestablePDFStreamEngine engine;
    private PDPage mockPage;

    // A simple mock/testable subclass of PDFStreamEngine to allow instantiation
    // and access to the protected 'level' field for testing.
    private static class TestablePDFStreamEngine extends PDFStreamEngine {
        public TestablePDFStreamEngine(PDPage page) {
            super(page);
            // PDFStreamEngine's default 'level' is 0, so no explicit initialization needed here
        }

        @Override
        protected void processOperator(Operator operator, List<COSBase> operands) throws IOException {
            // No-op for this test, as we are only testing decreaseLevel
        }

        @Override
        protected void processOperator(Operator operator, List<COSBase> operands, int level) throws IOException {
            // No-op for this test, as we are only testing decreaseLevel
        }
    }

    @BeforeEach
    public void setUp() throws IOException {
        mockPage = new PDPage(); // PDPage is a concrete class, can be instantiated
        engine = new TestablePDFStreamEngine(mockPage);
    }

    @Test
    void testDecreaseLevelFromZero() throws IOException {
        // Initial level in PDFStreamEngine is 0 by default
        Assertions.assertEquals(0, engine.level, "Initial level should be 0");

        // Decrease level once, it should go to -1 and trigger the error log within decreaseLevel()
        engine.decreaseLevel();
        Assertions.assertEquals(-1, engine.level, "Level should be -1 after one decrease");

        // Decrease level again, it should go to -2
        engine.decreaseLevel();
        Assertions.assertEquals(-2, engine.level, "Level should be -2 after two decreases");
    }
}
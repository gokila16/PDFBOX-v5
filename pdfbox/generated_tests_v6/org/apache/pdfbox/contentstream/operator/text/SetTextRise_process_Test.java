import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

// --- Helper/Dummy classes required for SetTextRise to compile and run as per test plan ---
// These classes are not explicitly in "PLANNED IMPORTS" but are necessary
// to make the provided 'process' method body compilable and to satisfy the assertions.
// They are defined within the same package to be accessible by SetTextRise.

/**
 * Minimal dummy for PDTextState to satisfy method calls in the method under test.
 */
class DummyPDTextState {
    public void setRise(float rise) {
        // No operation, just to satisfy the method call and prevent NullPointerException
    }
}

/**
 * Minimal dummy for PDGraphicsState to provide a dummy text state.
 */
class DummyPDGraphicsState {
    public
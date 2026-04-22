import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.junit.jupiter.api.*;

// Minimal supporting classes to make the test class compilable,
// adhering to the "no mocking framework" rule and handling the
// 'null' PDFStreamEngine passed in the test setup.

/**
 * Minimal stub for PDFGraphicsState.
 * Provides just enough functionality for SetLineJoinStyle to compile and run.
 */
class PDFGraphicsState {
    private int lineJoin;

    public void setLineJoin(int lineJoin) {
        this.lineJoin = lineJoin;
    }

    public int getLineJoin() { // Added for assertion in test
        return lineJoin;
    }
}

/**
 * Minimal stub for PDFStreamEngine.
 * Provides just enough functionality for SetLineJoinStyle to compile and run.
 * Handles the 'null' context passed in the test setup by always providing a valid GraphicsState.
 */
class PDFStreamEngine {
    private PDFGraphics
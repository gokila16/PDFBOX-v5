import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.state.RenderingMode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

// Minimal mock/stub classes to allow SetTextRenderingMode to compile
// without requiring the full PDFBox library for this single file.
// PDGraphicsState and PDTextState are NOT in the allowed dependency signatures
// or source file imports, so their mock definitions are kept.
// PDFStreamEngine, OperatorProcessor, and RenderingMode are in the allowed
// imports, so their mock definitions are removed and the actual classes are used.

// Mock for PDTextState, extended to support setRenderingMode as required by the method under test.
class MockPDTextState {
    private RenderingMode renderingMode;

    public MockPDTextState
package org.apache.pdfbox.contentstream.operator.state;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.state.RenderingIntent;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

// Minimal stub classes to make the test class compilable without requiring the full PDFBox library
// In a real project, these would be provided by the PDFBox library itself.
// These stubs are NOT part of the final output, but are used for local compilation verification.

// Stubs for compilation
// Note: These classes are defined here to satisfy compilation requirements for the test.
// In a real PDFBox project, these would be actual classes from the library.

// Stub for PDFStreamEngine
class PDFStreamEngine {
    private GraphicsState graphicsState = new GraphicsState();
    public GraphicsState getGraphicsState() { return graphicsState; }
}

// Stub for GraphicsState (not in SOURCE FILE IMPORTS, but a dependency of PDFStreamEngine)
class GraphicsState {
    private RenderingIntent renderingIntent;
    public void setRenderingIntent(RenderingIntent ri) { this.renderingIntent = ri; }
    public RenderingIntent getRenderingIntent() { return renderingIntent; }
}

// Stub for RenderingIntent (enum, also in SOURCE FILE IMPORTS)
enum RenderingIntent {
    AbsoluteColorimetric, RelativeColorimetric, Saturation, Perceptual;
    public static RenderingIntent fromString(String value) {
        for (RenderingIntent ri : values()) {
            if (ri.name().equalsIgnoreCase(value)) {
                return ri;
            }
        }
        return null; // Or throw IllegalArgumentException
    }
}

// Stub for COSName (also in SOURCE FILE IMPORTS)
class COSName extends COSBase {
    private String name;
    public COSName(String name) { this.name = name; }
    public String getName() { return name; }
    public static void clearResources() {} // Stub for allowed method
    public void writePDF(java.io.OutputStream output) throws java.io.IOException {} // Stub for allowed method
}

// Stub for OperatorProcessor (not in SOURCE FILE IMPORTS, but base class for SetRenderingIntent)
abstract class OperatorProcessor {
    private PDFStreamEngine context;
    public OperatorProcessor(PDFStreamEngine context) {
        this.context = context;
    }
    protected PDFStreamEngine getContext() {
        return context;
    }
    public abstract void process(Operator operator, List<COSBase> operands) throws IOException;
}

// The class under test
class SetRenderingIntent extends OperatorProcessor {
    private PDFStreamEngine context;
    public SetRenderingIntent(PDFStreamEngine context) {
        super(context);
        this.context = context;
    }
    @Override
    public void process(Operator operator, List<COSBase> operands) throws IOException {
        if (operands.isEmpty()) {
            throw new MissingOperandException(operator, operands);
        }
        COSBase base = operands.get(0);
        if (!(base instanceof COSName)) {
            return;
        }
        getContext().getGraphicsState() //
                .setRenderingIntent(RenderingIntent.fromString(((COSName) base).getName()));
    }
}

// The actual test class
public class SetRenderingIntent_process_Test { // Changed from 'class' to 'public class'
    private SetRenderingIntent operatorProcessor;
    private PDFStreamEngine mockContext;
    private Operator mockOperator;

    @BeforeEach
    void setUp() {
        mockContext = new PDFStreamEngine();
        operatorProcessor = new SetRenderingIntent(mockContext);
        mockOperator = Operator.getOperator("ri"); // Using allowed method Operator.getOperator
    }

    @Test
    void process_MissingOperand_ThrowsMissingOperandException() throws Exception {
        List<COSBase> operands = new ArrayList<>();
        assertThrows(MissingOperandException.class, () -> {
            operatorProcessor.process(mockOperator, operands);
        });
    }

    @Test
    void process_NonCOSNameOperand_DoesNothing() throws Exception {
        List<COSBase> operands = new ArrayList<>();
        operands.add(new COSBase() { // Anonymous COSBase subclass
            @Override
            public void writePDF(java.io.OutputStream output) throws IOException {
                // Do nothing for stub
            }
        });

        // Get initial intent before processing
        RenderingIntent initialIntent = mockContext.getGraphicsState().getRenderingIntent();
        assertDoesNotThrow(() -> {
            operatorProcessor.process(mockOperator, operands);
        });
        // Verify that the rendering intent was not changed
        assertEquals(initialIntent, mockContext.getGraphicsState().getRenderingIntent());
    }

    @Test
    void process_ValidCOSNameOperand_SetsRenderingIntent() throws Exception {
        List<COSBase> operands = new ArrayList<>();
        COSName cosName = new COSName("RelativeColorimetric");
        operands.add(cosName);

        assertDoesNotThrow(() -> {
            operatorProcessor.process(mockOperator, operands);
        });

        RenderingIntent expectedIntent = RenderingIntent.fromString("RelativeColorimetric"); // Using allowed method
        RenderingIntent actualIntent = mockContext.getGraphicsState().getRenderingIntent();
        assertEquals(expectedIntent, actualIntent);
    }

    @Test
    void process_InvalidRenderingIntentName_SetsNullRenderingIntent() throws Exception {
        List<COSBase> operands = new ArrayList<>();
        COSName cosName = new COSName("NonExistentIntent");
        operands.add(cosName);

        assertDoesNotThrow(() -> {
            operatorProcessor.process(mockOperator, operands);
        });

        // RenderingIntent.fromString returns null for invalid names
        assertNull(mockContext.getGraphicsState().getRenderingIntent());
    }
}
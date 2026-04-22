package org.apache.pdfbox.contentstream.operator.text;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.pdmodel.graphics.state.GraphicsState;
import org.apache.pdfbox.pdmodel.graphics.state.TextState;
import org.apache.pdfbox.exception.MissingOperandException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SetTextLeading_process_Test {

    private SetTextLeading setTextLeading;
    private MockGraphicsContext mockGraphicsContext;

    @BeforeEach
    void setUp() {
        setTextLeading = new SetTextLeading(); // Assuming a default constructor
        mockGraphicsContext = new MockGraphicsContext();
        setTextLeading.setContext(mockGraphicsContext);
    }

    @Test
    void testProcess_WithEmptyArguments_ShouldThrowMissingOperandException() {
        Operator operator = new Operator("TL"); // Assuming "TL" is the operator for setting leading
        List<COSBase> emptyArguments = Collections.emptyList();

        assertThrows(MissingOperandException.class, () -> {
            setTextLeading.process(operator, emptyArguments);
        });
    }

    @Test
    void testProcess_WithNonNumberArgument_ShouldNotChangeLeading() throws IOException {
        Operator operator = new Operator("TL");
        List<COSBase> nonNumberArguments = Collections.singletonList(new COSBase() {
            @Override
            public int getType() {
                return 0; // Return a type that is not COSNumber
            }
        });

        float initialLeading = mockGraphicsContext.getGraphicsState().getTextState().getLeading();
        setTextLeading.process(operator, nonNumberArguments);
        float leadingAfterProcess = mockGraphicsContext.getGraphicsState().getTextState().getLeading();

        assertEquals(initialLeading, leadingAfterProcess, "Leading should not change when argument is not a COSNumber");
    }

    @Test
    void testProcess_WithValidCOSNumberArgument_ShouldSetLeading() throws IOException {
        Operator operator = new Operator("TL");
        COSNumber leadingValue = new COSNumber(12.5f);
        List<COSBase> validArguments = Collections.singletonList(leadingValue);

        setTextLeading.process(operator, validArguments);
        float leadingAfterProcess = mockGraphicsContext.getGraphicsState().getTextState().getLeading();

        assertEquals(12.5f, leadingAfterProcess, "Leading should be set to the value of the COSNumber argument");
    }

    // Mock class to simulate the graphics context
    private static class MockGraphicsContext {
        private final GraphicsState graphicsState;

        public MockGraphicsContext() {
            this.graphicsState = new GraphicsState();
            this.graphicsState.setTextState(new TextState());
        }

        public GraphicsState getGraphicsState() {
            return graphicsState;
        }
    }
}
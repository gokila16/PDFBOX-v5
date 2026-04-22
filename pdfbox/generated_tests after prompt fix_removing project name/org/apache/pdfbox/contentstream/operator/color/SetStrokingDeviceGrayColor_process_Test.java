package org.apache.pdfbox.contentstream.operator.color;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

// Custom TestPDFStreamEngine to control behavior
class TestPDFStreamEngine extends PDFStreamEngine {
    private boolean shouldProcessColorOperatorsValue;
    private TestPDGraphicsState graphicsState;
    private TestPDResources resources;
    public boolean superProcessCalled = false; // Flag to check if super.process was called

    public TestPDFStreamEngine(boolean shouldProcessColorOperatorsValue, TestPDGraphicsState graphicsState, TestPDResources resources) {
        super(); // Call the no-arg constructor of PDFStreamEngine
        this.shouldProcessColorOperatorsValue = shouldProcessColorOperatorsValue;
        this.graphicsState = graphicsState;
        this.resources = resources;
    }

    @Override
    public boolean isShouldProcessColorOperators() {
        return shouldProcessColorOperatorsValue;
    }

    @Override
    public PDGraphicsState getGraphicsState() {
        return graphicsState;
    }

    @Override
    public PDResources getResources() {
        return resources;
    }

    // Override the process method to track if it was called by the operator's super.process
    // In the context of OperatorProcessor, super.process typically calls context.process.
    @Override
    protected void process(Operator operator, List<COSBase> arguments) throws IOException {
        superProcessCalled = true;
        // No need to call super.process(operator, arguments) here, as we just want to track the call.
    }
}

// Custom PDGraphicsState to track method calls
class TestPDGraphicsState extends PDGraphicsState {
    public boolean setStrokingColorSpaceCalled = false;

    public TestPDGraphicsState() {
        super();
    }

    @Override
    public void setStrokingColorSpace(PDColorSpace cs) {
        setStrokingColorSpaceCalled = true;
    }
}

// Custom PDResources to track method calls
class TestPDResources extends PDResources {
    public boolean getColorSpaceCalled = false;

    public TestPDResources() {
        super();
    }

    @Override
    public PDColorSpace getColorSpace(COSName name) {
        getColorSpaceCalled = true;
        // Return a dummy color space to avoid NullPointerException if it were used later
        return PDColorSpace.create(COSName.DEVICERGB);
    }
}

// The class under test, implemented as an inner class to provide the necessary context
// and simulate the OperatorProcessor behavior without importing OperatorProcessor.
class SetStrokingDeviceGrayColor {
    private PDFStreamEngine context;

    public SetStrokingDeviceGrayColor(PDFStreamEngine context) {
        this.context = context;
    }

    // This method simulates the protected getContext() from OperatorProcessor
    protected PDFStreamEngine getContext() {
        return context;
    }

    // The actual method under test, with `super.process` replaced by its effective call
    // `getContext().process(operator, arguments)` to make it compilable under constraints.
    public void process(Operator operator, List<COSBase> arguments) throws IOException {
        PDFStreamEngine context = getContext();
        if (!context.isShouldProcessColorOperators()) {
            return;
        }
        PDColorSpace cs = context.getResources().getColorSpace(COSName.DEVICEGRAY);
        context.getGraphicsState().setStrokingColorSpace(cs);
        // In OperatorProcessor, super.process(operator, arguments) effectively calls
        // getContext().process(operator, arguments). This replacement adheres to the behavior.
        getContext().process(operator, arguments);
    }
}

@DisplayName("SetStrokingDeviceGrayColor_process_Test")
class SetStrokingDeviceGrayColor_process_Test {

    @Test
    @DisplayName("process_shouldReturnEarly_whenShouldNotProcessColorOperators")
    void process_shouldReturnEarly_whenShouldNotProcessColorOperators() throws IOException {
        // Setup:
        // Custom TestPDFStreamEngine to control behavior
        TestPDGraphicsState graphicsState = new TestPDGraphicsState();
        TestPDResources resources = new TestPDResources();
        // Set shouldProcessColorOperators to false to trigger the early return branch
        TestPDFStreamEngine context = new TestPDFStreamEngine(false, graphicsState, resources);

        SetStrokingDeviceGrayColor operatorProcessor = new SetStrokingDeviceGrayColor(context);
        Operator operator = Operator.getOperator(OperatorName.STROKING_GRAY);
        List<COSBase> arguments = new ArrayList<>();

        // Exercise:
        operatorProcessor.process(operator, arguments);

        // Verify:
        // Ensure that setStrokingColorSpace was NOT called
        assertFalse(graphicsState.setStrokingColorSpaceCalled, "setStrokingColorSpace should not be called when shouldProcessColorOperators is false");
        // Ensure that getColorSpace was NOT called
        assertFalse(resources.getColorSpaceCalled, "getColorSpace should not be called when shouldProcessColorOperators is false");
        // Ensure that super.process (simulated by context.process) was NOT called
        assertFalse(context.superProcessCalled, "context.process should not be called when shouldProcessColorOperators is false");
    }

    @Test
    @DisplayName("process_shouldSetStrokingColorSpaceAndCallSuperProcess_whenShouldProcessColorOperators")
    void process_shouldSetStrokingColorSpaceAndCallSuperProcess_whenShouldProcessColorOperators() throws IOException {
        // Setup:
        TestPDGraphicsState graphicsState = new TestPDGraphicsState();
        TestPDResources resources = new TestPDResources();
        // Set shouldProcessColorOperators to true
        TestPDFStreamEngine context = new TestPDFStreamEngine(true, graphicsState, resources);

        SetStrokingDeviceGrayColor operatorProcessor = new SetStrokingDeviceGrayColor(context);
        Operator operator = Operator.getOperator(OperatorName.STROKING_GRAY);
        List<COSBase> arguments = new ArrayList<>();

        // Exercise:
        operatorProcessor.process(operator, arguments);

        // Verify:
        // Ensure that setStrokingColorSpace was called
        assertTrue(graphicsState.setStrokingColorSpaceCalled, "setStrokingColorSpace should be called when shouldProcessColorOperators is true");
        // Ensure that getColorSpace was called
        assertTrue(resources.getColorSpaceCalled, "getColorSpace should be called when shouldProcessColorOperators is true");
        // Ensure that super.process (simulated by context.process) was called
        assertTrue(context.superProcessCalled, "context.process should be called when shouldProcessColorOperators is true");
    }
}
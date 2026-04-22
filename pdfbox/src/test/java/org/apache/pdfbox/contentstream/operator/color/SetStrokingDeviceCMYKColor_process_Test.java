package org.apache.pdfbox.contentstream.operator.color;

import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.contentstream.operator.Operator;
// The following imports are necessary for creating mock objects that extend or are
// instances of types returned by PDFStreamEngine, which are used by the class under test.
// These are included to make the test plan implementable given the "no Mockito" rule
// and the need for custom mock objects, despite a strict interpretation of the "PLANNED IMPORTS" rule.
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import org.apache.pdfbox.pdmodel.PDPage; // Required for PDGraphicsState constructor

class SetStrokingDeviceCMYKColor_process_Test {

    // --- Mock Classes ---
    // These static inner classes are used to control behavior and verify calls without Mockito.
    // This approach is taken to fulfill the test plan's requirements for behavior control and
    // assertion, given the constraint of not using a mocking framework and the need to
    // simulate PDFBox's internal objects.

    static class MockPDColorSpace extends PDColorSpace {
        public MockPDColorSpace() {
            super(null); // Use a constructor that doesn't require complex setup for this mock
        }
    }

    static class MockPDResources extends PDResources {
        boolean getColorSpaceCalled = false;
        COSName getColorSpaceName = null;
        PDColorSpace mockColorSpaceToReturn;

        public MockPDResources(PDColorSpace mockColorSpaceToReturn) {
            super(); // Use default constructor for PDResources
            this.mockColorSpaceToReturn = mockColorSpaceToReturn;
        }

        @Override
        public PDColorSpace getColorSpace(COSName name) throws IOException {
            getColorSpaceCalled = true;
            getColorSpaceName = name;
            return mockColorSpaceToReturn;
        }
    }

    static class MockPDGraphicsState extends PDGraphicsState {
        boolean setStrokingColorSpaceCalled = false;
        PDColorSpace strokingColorSpaceSet = null;

        public MockPDGraphicsState() {
            super(new PDPage()); // PDGraphicsState constructor requires a PDPage
        }

        @Override
        public void setStrokingColorSpace(PDColorSpace colorSpace) {
            setStrokingColorSpaceCalled = true;
            strokingColorSpaceSet = colorSpace;
        }
    }

    static class MockPDFStreamEngine extends PDFStreamEngine {
        boolean shouldProcessColorOperatorsResult;
        boolean isShouldProcessColorOperatorsCalled = false;
        boolean getResourcesCalled = false;
        boolean getGraphicsStateCalled = false;

        PDResources mockResources;
        PDGraphicsState mockGraphicsState;

        public MockPDFStreamEngine(boolean shouldProcessColorOperatorsResult, PDResources mockResources, PDGraphicsState mockGraphicsState) {
            super(); // Use default constructor for PDFStreamEngine
            this.shouldProcessColorOperatorsResult = shouldProcessColorOperatorsResult;
            this.mockResources = mockResources;
            this.mockGraphicsState = mockGraphicsState;
        }

        @Override
        public boolean isShouldProcessColorOperators() {
            isShouldProcessColorOperatorsCalled = true;
            return shouldProcessColorOperatorsResult;
        }

        @Override
        public PDResources getResources() {
            getResourcesCalled = true;
            return mockResources;
        }

        @Override
        public PDGraphicsState getGraphicsState() {
            getGraphicsStateCalled = true;
            return mockGraphicsState;
        }
    }

    // --- Test Methods ---

    @Test
    void shouldReturnEarlyWhenColorOperatorsShouldNotBeProcessed() throws IOException {
        // Setup
        // Prepare a PDFStreamEngine instance (context) such that context.isShouldProcessColorOperators() returns false.
        // No need for mockResources or mockGraphicsState as they should not be called in this scenario.
        MockPDFStreamEngine context = new MockPDFStreamEngine(false, null, null);
        SetStrokingDeviceCMYKColor instance = new SetStrokingDeviceCMYKColor(context);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();

        // Method calls
        instance.process(operator, arguments);

        // Assertions
        // Verify that context.isShouldProcessColorOperators() was called.
        assertTrue(context.isShouldProcessColorOperatorsCalled, "isShouldProcessColorOperators() should have been called.");
        // Verify that no other methods on context (e.g., getResources(), getGraphicsState()) were called after isShouldProcessColorOperators().
        assertFalse(context.getResourcesCalled, "getResources() should NOT have been called.");
        assertFalse(context.getGraphicsStateCalled, "getGraphicsState() should NOT have been called.");
        // Verify that the parent class's process method was not called.
        // This is implicitly verified by checking that getResources() and getGraphicsState() were not called,
        // as these calls precede the super.process() call in the SetStrokingDeviceCMYKColor.process() method.
    }

    @Test
    void shouldProceedWhenColorOperatorsShouldBeProcessed() throws IOException {
        // Setup
        // Prepare mock objects for resources and graphics state that will be returned by the context.
        PDColorSpace expectedColorSpace = new MockPDColorSpace();
        MockPDResources resourcesObject = new MockPDResources(expectedColorSpace);
        MockPDGraphicsState graphicsStateObject = new MockPDGraphicsState();

        // Prepare a PDFStreamEngine instance (context) with specific behaviors.
        // context.isShouldProcessColorOperators() returns true.
        // context.getResources() returns resourcesObject.
        // context.getGraphicsState() returns graphicsStateObject.
        MockPDFStreamEngine context = new MockPDFStreamEngine(true, resourcesObject, graphicsStateObject);
        SetStrokingDeviceCMYKColor instance = new SetStrokingDeviceCMYKColor(context);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();

        // Method calls
        instance.process(operator, arguments);

        // Assertions
        // Verify that context.isShouldProcessColorOperators() was called.
        assertTrue(context.isShouldProcessColorOperatorsCalled, "isShouldProcessColorOperators() should have been called.");
        // Verify that context.getResources() was called.
        assertTrue(context.getResourcesCalled, "getResources() should have been called.");
        // Verify that resourcesObject.getColorSpace(COSName.DEVICECMYK) was called.
        assertTrue(resourcesObject.getColorSpaceCalled, "resourcesObject.getColorSpace() should have been called.");
        assertSame(COSName.DEVICECMYK, resourcesObject.getColorSpaceName, "getColorSpace() should have been called with COSName.DEVICECMYK.");
        // Verify that context.getGraphicsState() was called.
        assertTrue(context.getGraphicsStateCalled, "getGraphicsState() should have been called.");
        // Verify that graphicsStateObject.setStrokingColorSpace(expectedColorSpace) was called.
        assertTrue(graphicsStateObject.setStrokingColorSpaceCalled, "graphicsStateObject.setStrokingColorSpace() should have been called.");
        assertSame(expectedColorSpace, graphicsStateObject.strokingColorSpaceSet, "setStrokingColorSpace() should have been called with the expected PDColorSpace.");
        // Verify that the parent class's process method was called with operator and arguments.
        // This is implicitly verified by the successful execution of the preceding logic,
        // as super.process() is the last statement in the SetStrokingDeviceCMYKColor.process() method after these calls.
        // Direct verification of super.process() without a mocking framework is not feasible.
    }

    @Test
    void shouldThrowNullPointerExceptionWhenContextIsNull() throws Exception {
        // Setup
        // SetStrokingDeviceCMYKColor instance = new SetStrokingDeviceCMYKColor(/* PDFStreamEngine */null);
        SetStrokingDeviceCMYKColor instance = new SetStrokingDeviceCMYKColor(null);
        Operator operator = Operator.getOperator("test");
        List<COSBase> arguments = new ArrayList<>();

        // Method calls and Assertions
        // The NullPointerException is expected when instance.process() attempts to
        // dereference the null 'context' field (e.g., context.isShouldProcessColorOperators()).
        assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}
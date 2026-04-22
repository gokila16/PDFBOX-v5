package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.ArrayDeque;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.apache.pdfbox.pdmodel.graphics.color.PDPattern;
import org.apache.pdfbox.pdmodel.graphics.color.PDSeparation;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceN;
import org.apache.pdfbox.pdmodel.graphics.color.PDICCBased;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.util.NumberFormatUtil;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDShadingPattern;
import org.apache.pdfbox.pdmodel.function.PDFunctionType0;
import java.util.Arrays;

public class PDAbstractContentStream_setStrokingColor_0_Test {

    private PDDocument document;
    private PDPage page;
    private TestablePDAbstractContentStream contentStream;

    /**
     * Helper class to capture method calls and expose internal state for testing.
     * This class extends PDAbstractContentStream to allow testing of its protected methods
     * and internal state like the strokingColorSpaceStack.
     */
    static class TestablePDAbstractContentStream extends PDAbstractContentStream {
        final List<String> capturedOperators = new ArrayList<>();
        final List<List<COSBase>> capturedOperands = new ArrayList<>();

        public TestablePDAbstractContentStream(PDDocument document, PDPage page) {
            super(document, page);
        }

        // Expose the protected strokingColorSpaceStack for direct inspection
        public Deque<PDColorSpace> getStrokingColorSpaceStack() {
            return strokingColorSpaceStack;
        }

        @Override
        protected void writeOperator(String operator, COSBase... operands) throws IOException {
            capturedOperators.add(operator);
            List<COSBase> currentOperands = new ArrayList<>();
            if (operands != null) {
                currentOperands.addAll(Arrays.asList(operands));
            }
            capturedOperands.add(currentOperands);
        }

        public List<String> getCapturedOperators() {
            return capturedOperators;
        }

        public List<List<COSBase>> getCapturedOperands() {
            return capturedOperands;
        }

        // Minimal implementations for abstract methods not relevant to setStrokingColor
        @Override
        public void close() throws IOException { /* no-op */ }

        @Override
        public void setNonStrokingColor(PDColor color) throws IOException { /* no-op */ }

        @Override
        public void setNonStrokingColor(PDColorSpace colorSpace) throws IOException { /* no-op */ }

        @Override
        public void setNonStrokingColor(float r, float g, float b) throws IOException { /* no-op */ }

        @Override
        public void setNonStrokingColor(float c, float m, float y, float k) throws IOException { /* no-op */ }

        @Override
        public void setNonStrokingColor(float gray) throws IOException { /* no-op */ }

        @Override
        public void setStrokingColor(PDColorSpace colorSpace) throws IOException { /* no-op */ }

        @Override
        public void setStrokingColor(float r, float g, float b) throws IOException { /* no-op */ }

        @Override
        public void setStrokingColor(float c, float m, float y, float k) throws IOException { /* no-op */ }

        @Override
        public void setStrokingColor(float gray) throws IOException { /* no-op */ }
    }

    @BeforeEach
    void setUp() {
        document = new PDDocument();
        page = new PDPage();
        contentStream = new TestablePDAbstractContentStream(document, page);
    }

    @Test
    void testSetStrokingColor_EmptyStack_DeviceRGB_SC() throws IOException {
        // Branch 1: strokingColorSpaceStack.isEmpty() -> true
        // Branch 3: color.getColorSpace() instanceof PDPattern -> false
        // Branch 4: color.getColorSpace() instanceof PDPattern || ... -> false (PDDeviceRGB)

        PDColorSpace rgbCS = PDDeviceRGB.INSTANCE;
        PDColor rgbColor = new PDColor(new COSArray(COSFloat.get(1.0f), COSFloat.get(0.0f), COSFloat.get(0.0f)), rgbCS);

        contentStream.setStrokingColor(rgbColor);

        // Assertions
        assertEquals(2, contentStream.getCapturedOperators().size());
        assertEquals(OperatorName.STROKING_COLOR_SPACE, contentStream.getCapturedOperators().get(0));
        assertEquals(OperatorName.STROKING_COLOR, contentStream.getCapturedOperators().get(1));

        List<COSBase> csOperands = contentStream.getCapturedOperands().get(0);
        assertEquals(1, csOperands.size());
        assertSame(rgbCS.getName(), csOperands.get(0));

        List<COSBase> scOperands = contentStream.getCapturedOperands().get(1);
        assertEquals(3, scOperands.size());
        assertEquals(COSFloat.get(1.0f), scOperands.get(0));
        assertEquals(COSFloat.get(0.0f), scOperands.get(1));
        assertEquals(COSFloat.get(0.0f), scOperands.get(2));

        assertFalse(contentStream.getStrokingColorSpaceStack().isEmpty());
        assertSame(rgbCS, contentStream.getStrokingColorSpaceStack().peek());
    }

    @Test
    void testSetStrokingColor_EmptyStack_Pattern_SCN() throws IOException {
        // Branch 1: strokingColorSpaceStack.isEmpty() -> true
        // Branch 3: color.getColorSpace() instanceof PDPattern -> true
        // Branch 4: color.getColorSpace() instanceof PDPattern || ... -> true (PDPattern)

        COSName patternName = COSName.getPDFName("P1");
        PDPattern patternCS = new PDPattern(new COSDictionary()); // Dictionary can be empty for this test
        PDColor patternColor = new PDColor(patternName, patternCS);

        contentStream.setStrokingColor(patternColor);

        // Assertions
        assertEquals(2, contentStream.getCapturedOperators().size());
        assertEquals(OperatorName.STROKING_COLOR_SPACE, contentStream.getCapturedOperators().get(0));
        assertEquals(OperatorName.STROKING_COLOR_NOCM, contentStream.getCapturedOperators().get(1)); // SCN

        List<COSBase> csOperands = contentStream.getCapturedOperands().get(0);
        assertEquals(1, csOperands.size());
        assertSame(COSName.PATTERN, csOperands.get(0)); // COSName.PATTERN

        List<COSBase> scnOperands = contentStream.getCapturedOperands().get(1);
        assertEquals(1, scnOperands.size());
        assertSame(patternName, scnOperands.get(0));

        assertFalse(contentStream.getStrokingColorSpaceStack().isEmpty());
        assertSame(patternCS, contentStream.getStrokingColorSpaceStack().peek());
    }

    @Test
    void testSetStrokingColor_EmptyStack_Separation_SCN() throws IOException {
        // Branch 1: strokingColorSpaceStack.isEmpty() -> true
        // Branch 3: color.getColorSpace() instanceof PDPattern -> false
        // Branch 4: color.getColorSpace() instanceof PDPattern || ... -> true (PDSeparation)

        COSName spotColorName = COSName.getPDFName("SpotColor");
        PDFunctionType0 tintTransform = new PDFunctionType0(new COSDictionary());
        
        // PDSeparation.create is hallucinated. Construct COSArray manually.
        COSArray separationArray = new COSArray();
        separationArray.add(COSName.SEPARATION);
        separationArray.add(spotColorName);
        separationArray.add(PDDeviceCMYK.INSTANCE.getCOSObject()); // Get COSName.DEVICECMYK
        separationArray.add(tintTransform.getCOSObject()); // Get the COSDictionary of the function
        PDSeparation separationCS = new PDSeparation(separationArray);

        PDColor separationColor = new PDColor(new COSArray(COSFloat.get(0.5f)), separationCS);

        contentStream.setStrokingColor(separationColor);

        // Assertions
        assertEquals(2, contentStream.getCapturedOperators().size());
        assertEquals(OperatorName.STROKING_COLOR_SPACE, contentStream.getCapturedOperators().get(0));
        assertEquals(OperatorName.STROKING_COLOR_NOCM, contentStream.getCapturedOperators().get(1)); // SCN

        List<COSBase> csOperands = contentStream.getCapturedOperands().get(0);
        assertEquals(1, csOperands.size());
        assertSame(COSName.SEPARATION, csOperands.get(0)); // COSName.SEPARATION

        List<COSBase> scnOperands = contentStream.getCapturedOperands().get(1);
        assertEquals(1, scnOperands.size());
        assertEquals(COSFloat.get(0.5f), scnOperands.get(0));

        assertFalse(contentStream.getStrokingColorSpaceStack().isEmpty());
        assertSame(separationCS, contentStream.getStrokingColorSpaceStack().peek());
    }

    @Test
    void testSetStrokingColor_StackNotEmpty_ColorSpaceChanged_DeviceCMYK_SC() throws IOException {
        // Branch 1: strokingColorSpaceStack.isEmpty() -> false
        // Branch 2: strokingColorSpaceStack.peek() != color.getColorSpace() -> true
        // Branch 3: color.getColorSpace() instanceof PDPattern -> false
        // Branch 4: color.getColorSpace() instanceof PDPattern || ... -> false (PDDeviceCMYK)

        PDColorSpace initialCS = PDDeviceGray.INSTANCE;
        contentStream.getStrokingColorSpaceStack().push(initialCS);

        PDColorSpace cmykCS = PDDeviceCMYK.INSTANCE;
        PDColor cmykColor = new PDColor(new COSArray(COSFloat.get(0.0f), COSFloat.get(1.0f), COSFloat.get(1.0f), COSFloat.get(0.0f)), cmykCS);

        contentStream.setStrokingColor(cmykColor);

        // Assertions
        assertEquals(2, contentStream.getCapturedOperators().size());
        assertEquals(OperatorName.STROKING_COLOR_SPACE, contentStream.getCapturedOperators().get(0));
        assertEquals(OperatorName.STROKING_COLOR, contentStream.getCapturedOperators().get(1));

        List<COSBase> csOperands = contentStream.getCapturedOperands().get(0);
        assertEquals(1, csOperands.size());
        assertSame(cmykCS.getName(), csOperands.get(0));

        List<COSBase> scOperands = contentStream.getCapturedOperands().get(1);
        assertEquals(4, scOperands.size());
        assertEquals(COSFloat.get(0.0f), scOperands.get(0));
        assertEquals(COSFloat.get(1.0f), scOperands.get(1));
        assertEquals(COSFloat.get(1.0f), scOperands.get(2));
        assertEquals(COSFloat.get(0.0f), scOperands.get(3));

        assertFalse(contentStream.getStrokingColorSpaceStack().isEmpty());
        assertEquals(2, contentStream.getStrokingColorSpaceStack().size()); // Initial + new
        assertSame(cmykCS, contentStream.getStrokingColorSpaceStack().peek());
    }

    @Test
    void testSetStrokingColor_StackNotEmpty_ColorSpaceChanged_ICCBased_SCN() throws IOException {
        // Branch 1: strokingColorSpaceStack.isEmpty() -> false
        // Branch 2: strokingColorSpaceStack.peek() != color.getColorSpace() -> true
        // Branch 3: color.getColorSpace() instanceof PDPattern -> false
        // Branch 4: color.getColorSpace() instanceof PDPattern || ... -> true (PDICCBased)

        PDColorSpace initialCS = PDDeviceRGB.INSTANCE;
        contentStream.getStrokingColorSpaceStack().push(initialCS);

        COSArray iccArray = new COSArray();
        iccArray.add(COSName.ICCBASED);
        COSArray numComponents = new COSArray();
        numComponents.add(COSName.getPDFName("A"));
        numComponents.add(COSName.getPDFName("B"));
        numComponents.add(COSName.getPDFName("C"));
        iccArray.add(numComponents);
        PDICCBased iccCS = new PDICCBased(iccArray);
        PDColor iccColor = new PDColor(new COSArray(COSFloat.get(0.1f), COSFloat.get(0.2f), COSFloat.get(0.3f)), iccCS);

        contentStream.setStrokingColor(iccColor);

        // Assertions
        assertEquals(2, contentStream.getCapturedOperators().size());
        assertEquals(OperatorName.STROKING_COLOR_SPACE, contentStream.getCapturedOperators().get(0));
        assertEquals(OperatorName.STROKING_COLOR_NOCM, contentStream.getCapturedOperators().get(1)); // SCN

        List<COSBase> csOperands = contentStream.getCapturedOperands().get(0);
        assertEquals(1, csOperands.size());
        assertSame(COSName.ICCBASED, csOperands.get(0)); // COSName.ICCBASED

        List<COSBase> scnOperands = contentStream.getCapturedOperands().get(1);
        assertEquals(3, scnOperands.size());
        assertEquals(COSFloat.get(0.1f), scnOperands.get(0));
        assertEquals(COSFloat.get(0.2f), scnOperands.get(1));
        assertEquals(COSFloat.get(0.3f), scnOperands.get(2));

        assertFalse(contentStream.getStrokingColorSpaceStack().isEmpty());
        assertEquals(2, contentStream.getStrokingColorSpaceStack().size());
        assertSame(iccCS, contentStream.getStrokingColorSpaceStack().peek());
    }

    @Test
    void testSetStrokingColor_StackNotEmpty_ColorSpaceSame_DeviceGray_SC() throws IOException {
        // Branch 1: strokingColorSpaceStack.isEmpty() -> false
        // Branch 2: strokingColorSpaceStack.peek() != color.getColorSpace() -> false
        // Branch 3: color.getColorSpace() instanceof PDPattern -> false
        // Branch 4: color.getColorSpace() instanceof PDPattern || ... -> false (PDDeviceGray)

        PDColorSpace grayCS = PDDeviceGray.INSTANCE;
        contentStream.getStrokingColorSpaceStack().push(grayCS);

        PDColor grayColor = new PDColor(new COSArray(COSFloat.get(0.5f)), grayCS);

        contentStream.setStrokingColor(grayColor);

        // Assertions
        assertEquals(1, contentStream.getCapturedOperators().size()); // CS operator skipped
        assertEquals(OperatorName.STROKING_COLOR, contentStream.getCapturedOperators().get(0));

        List<COSBase> scOperands = contentStream.getCapturedOperands().get(0);
        assertEquals(1, scOperands.size());
        assertEquals(COSFloat.get(0.5f), scOperands.get(0));

        assertFalse(contentStream.getStrokingColorSpaceStack().isEmpty());
        assertEquals(1, contentStream.getStrokingColorSpaceStack().size());
        assertSame(grayCS, contentStream.getStrokingColorSpaceStack().peek());
    }

    @Test
    void testSetStrokingColor_StackNotEmpty_ColorSpaceSame_DeviceN_SCN() throws IOException {
        // Branch 1: strokingColorSpaceStack.isEmpty() -> false
        // Branch 2: strokingColorSpaceStack.peek() != color.getColorSpace() -> false
        // Branch 3: color.getColorSpace() instanceof PDPattern -> false
        // Branch 4: color.getColorSpace() instanceof PDPattern || ... -> true (PDDeviceN)

        List<COSName> names = Arrays.asList(COSName.getPDFName("Spot1"), COSName.getPDFName("Spot2"));
        PDFunctionType0 tintTransform = new PDFunctionType0(new COSDictionary());
        
        // PDDeviceN.create is hallucinated. Construct COSArray manually.
        COSArray deviceNArray = new COSArray();
        deviceNArray.add(COSName.DEVICEN);
        COSArray namesArray = new COSArray();
        for (COSName name : names) {
            namesArray.add(name);
        }
        deviceNArray.add(namesArray);
        deviceNArray.add(PDDeviceCMYK.INSTANCE.getCOSObject()); // Get COSName.DEVICECMYK
        deviceNArray.add(tintTransform.getCOSObject()); // Get the COSDictionary of the function
        PDDeviceN deviceNCS = new PDDeviceN(deviceNArray);

        contentStream.getStrokingColorSpaceStack().push(deviceNCS);

        PDColor deviceNColor = new PDColor(new COSArray(COSFloat.get(0.2f), COSFloat.get(0.8f)), deviceNCS);

        contentStream.setStrokingColor(deviceNColor);

        // Assertions
        assertEquals(1, contentStream.getCapturedOperators().size()); // CS operator skipped
        assertEquals(OperatorName.STROKING_COLOR_NOCM, contentStream.getCapturedOperators().get(0)); // SCN

        List<COSBase> scnOperands = contentStream.getCapturedOperands().get(0);
        assertEquals(2, scnOperands.size());
        assertEquals(COSFloat.get(0.2f), scnOperands.get(0));
        assertEquals(COSFloat.get(0.8f), scnOperands.get(1));

        assertFalse(contentStream.getStrokingColorSpaceStack().isEmpty());
        assertEquals(1, contentStream.getStrokingColorSpaceStack().size());
        assertSame(deviceNCS, contentStream.getStrokingColorSpaceStack().peek());
    }
}
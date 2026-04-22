import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

// Mock classes for the purpose of the test
class CIDFont {
    public List<Number> getFontMatrix() {
        return null; // Placeholder
    }
}

class T1Font {
    public List<Number> getFontMatrix() {
        return null; // Placeholder
    }
}

class Matrix {
    private float a, b, c, d, e, f;

    public Matrix(float a, float b, float c, float d, float e, float f) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }

    public float getA() { return a; }
    public float getB() { return b; }
    public float getC() { return c; }
    public float getD() { return d; }
    public float getE() { return e; }
    public float getF() { return f; }
}

class PDCIDFontType0 {
    private CIDFont cidFont;
    private T1Font t1Font;

    public PDCIDFontType0(CIDFont cidFont, T1Font t1Font) {
        this.cidFont = cidFont;
        this.t1Font = t1Font;
    }

    public final Matrix getFontMatrix() {
        List<Number> fontMatrix = (cidFont != null) ? cidFont.getFontMatrix() : t1Font.getFontMatrix();
        if (fontMatrix == null) {
            return new Matrix(0.001f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
        }
        return new Matrix(fontMatrix.get(0).floatValue(), fontMatrix.get(1).floatValue(),
                fontMatrix.get(2).floatValue(), fontMatrix.get(3).floatValue(),
                fontMatrix.get(4).floatValue(), fontMatrix.get(5).floatValue());
    }

    public void setCidFont(CIDFont cidFont) {
        this.cidFont = cidFont;
    }
}

class PDCIDFontType0_getFontMatrix_Test {

    private PDCIDFontType0 cidFontType0;
    private CIDFont cidFontMock;
    private T1Font t1FontMock;

    @BeforeEach
    void setUp() {
        // Mocking the necessary classes
        cidFontMock = mock(CIDFont.class);
        t1FontMock = mock(T1Font.class);
        cidFontType0 = new PDCIDFontType0(cidFontMock, t1FontMock);
    }

    @Test
    void testGetFontMatrix_WithCidFont_ReturnsCorrectMatrix() {
        // Arrange
        List<Number> fontMatrixNumbers = Arrays.asList(1.0, 0.0, 0.0, 1.0, 0.0, 0.0);
        when(cidFontMock.getFontMatrix()).thenReturn(fontMatrixNumbers);

        // Act
        Matrix resultMatrix = cidFontType0.getFontMatrix();

        // Assert
        assertEquals(1.0f, resultMatrix.getA(), 0.0001f);
        assertEquals(0.0f, resultMatrix.getB(), 0.0001f);
        assertEquals(0.0f, resultMatrix.getC(), 0.0001f);
        assertEquals(1.0f, resultMatrix.getD(), 0.0001f);
        assertEquals(0.0f, resultMatrix.getE(), 0.0001f);
        assertEquals(0.0f, resultMatrix.getF(), 0.0001f);
    }

    @Test
    void testGetFontMatrix_WithT1Font_ReturnsCorrectMatrix() throws IOException {
        // Arrange
        List<Number> fontMatrixNumbers = Arrays.asList(0.5, 0.0, 0.0, 0.5, 10.0, 20.0);
        when(t1FontMock.getFontMatrix()).thenReturn(fontMatrixNumbers);
        cidFontType0.setCidFont(null); // Ensure cidFont is null to use T1Font

        // Act
        Matrix resultMatrix = cidFontType0.getFontMatrix();

        // Assert
        assertEquals(0.5f, resultMatrix.getA(), 0.0001f);
        assertEquals(0.0f, resultMatrix.getB(), 0.0001f);
        assertEquals(0.0f, resultMatrix.getC(), 0.0001f);
        assertEquals(0.5f, resultMatrix.getD(), 0.0001f);
        assertEquals(10.0f, resultMatrix.getE(), 0.0001f);
        assertEquals(20.0f, resultMatrix.getF(), 0.0001f);
    }

    @Test
    void testGetFontMatrix_WhenFontMatrixIsNull_ReturnsDefaultMatrix() {
        // Arrange
        when(cidFontMock.getFontMatrix()).thenReturn(null);
        cidFontType0.setCidFont(cidFontMock); // Ensure cidFont is set

        // Act
        Matrix resultMatrix = cidFontType0.getFontMatrix();

        // Assert
        assertEquals(0.001f, resultMatrix.getA(), 0.0001f);
        assertEquals(0.0f, resultMatrix.getB(), 0.0001f);
        assertEquals(0.0f, resultMatrix.getC(), 0.0001f);
        assertEquals(0.001f, resultMatrix.getD(), 0.0001f);
        assertEquals(0.0f, resultMatrix.getE(), 0.0001f);
        assertEquals(0.0f, resultMatrix.getF(), 0.0001f);
    }

    @Test
    void testGetFontMatrix_WhenIOExceptionOccurs_ReturnsDefaultMatrix() throws IOException {
        // Arrange
        when(t1FontMock.getFontMatrix()).thenThrow(new IOException("Test Exception"));
        cidFontType0.setCidFont(null); // Ensure cidFont is null to use T1Font
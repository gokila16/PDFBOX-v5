package com.example.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.adobe.pdf.fdf.FDFAnnotationSquare;

public class FDFAnnotationSquareTest {

    @Test
    void testFDFAnnotationSquareInstantiation() throws Exception {
        FDFAnnotationSquare square = new FDFAnnotationSquare();
        assertNotNull(square);
    }
}
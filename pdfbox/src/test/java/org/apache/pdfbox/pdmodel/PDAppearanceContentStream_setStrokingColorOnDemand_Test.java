package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;

public class PDAppearanceContentStream_setStrokingColorOnDemand_Test {

    @Test
    void setStrokingColorOnDemand_colorIsNull_returnsFalse() throws IOException {
        // Fix: Provide a non-null PDAppearanceStream to the constructor
        // PDDocument is in the same package, so no explicit import is needed.
        PDDocument document = new PDDocument(); 
        PDAppearanceStream appearance = new PDAppearanceStream(document);
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        
        PDColor color = (PDColor) null;
        boolean result = instance.setStrokingColorOnDemand(color);
        Assertions.assertEquals(false, result);
        document.close(); // Clean up resources
    }

    @Test
    void setStrokingColorOnDemand_colorHasEmptyComponents_returnsFalse() throws IOException {
        // Fix: Provide a non-null PDAppearanceStream to the constructor
        // PDDocument is in the same package, so no explicit import is needed.
        PDDocument document = new PDDocument(); 
        PDAppearanceStream appearance = new PDAppearanceStream(document);
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        
        COSArray cosArray = new COSArray();
        PDColor color = new PDColor(cosArray, (org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace) null);
        boolean result = instance.setStrokingColorOnDemand(color);
        Assertions.assertEquals(false, result);
        document.close(); // Clean up resources
    }

    @Test
    void setStrokingColorOnDemand_colorHasComponents_returnsTrue() throws IOException {
        // Fix: Provide a non-null PDAppearanceStream to the constructor
        // PDDocument is in the same package, so no explicit import is needed.
        PDDocument document = new PDDocument(); 
        PDAppearanceStream appearance = new PDAppearanceStream(document);
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearance);
        
        COSArray cosArray = new COSArray();
        cosArray.add(COSName.getPDFName("R")); // Add a component to make length > 0
        PDColor color = new PDColor(cosArray, (org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace) null);
        boolean result = instance.setStrokingColorOnDemand(color);
        Assertions.assertEquals(true, result);
        document.close(); // Clean up resources
    }
}
package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;

public class PDButton_getDefaultValue_Test {

    private COSBase inheritableAttribute;

    private COSBase getInheritableAttribute(COSName name) {
        return inheritableAttribute;
    }

    public String getDefaultValue() {
        COSBase value = getInheritableAttribute(COSName.DV);
        if (value instanceof COSName) {
            return ((COSName) value).getName();
        } else {
            return "";
        }
    }

    @Test
    public void getDefaultValueReturnsCOSNameValue() throws Exception {
        inheritableAttribute = new COSString("defaultValue"); // Simulating the return of getInheritableAttribute(COSName.DV)
        String result = getDefaultValue(); // Assuming inheritableAttribute is set up correctly in the context
        Assertions.assertEquals("defaultValue", result);
    }

    @Test
    public void getDefaultValueReturnsEmptyStringForNonCOSName() throws Exception {
        inheritableAttribute = new COSString("notACOSName"); // Simulating a non-COSName return
        String result = getDefaultValue(); // Assuming inheritableAttribute is set up correctly in the context
        Assertions.assertEquals("", result);
    }

    @Test
    public void getDefaultValueHandlesNullInheritableAttribute() throws Exception {
        inheritableAttribute = null; // Simulating a null return
        Assertions.assertThrows(NullPointerException.class, () -> getDefaultValue());
    }
}
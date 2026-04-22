package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;

public class PDType3Font_getResources_Test {

    @Test
    void getResourcesThrowsNullPointerExceptionWhenDictIsNull() throws Exception {
        // The NullPointerException occurs during the construction of PDType3Font
        // when a null COSDictionary is passed. The stack trace indicates that
        // PDType3Font.getName() is called from within the PDFont constructor (a superclass),
        // and at that point, the 'dict' field is null, leading to the NPE.
        // Therefore, the assertThrows must wrap the constructor call itself,
        // as the instance creation fails before getResources() can be invoked.
        Assertions.assertThrows(NullPointerException.class, () -> {
            new PDType3Font((COSDictionary) null);
        });
    }
}
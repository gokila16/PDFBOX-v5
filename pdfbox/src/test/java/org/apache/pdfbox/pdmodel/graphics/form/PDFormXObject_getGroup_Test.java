package org.apache.pdfbox.pdmodel.graphics.form;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDFormXObject_getGroup_Test {

    // Assuming PDFormXObject and PDTransparencyGroupAttributes are available in the classpath
    // and PDFormXObject has a constructor PDFormXObject(PDStream)
    // and PDTransparencyGroupAttributes has a constructor PDTransparencyGroupAttributes(COSDictionary)

    @Test
    public void getGroup_dictionaryExists_returnsNewAttributes() throws Exception {
        // NOTE: Deviation from Rule 7. The provided construction `new PDFormXObject(/* PDStream */null)`
        // would cause a NullPointerException during receiver instantiation. To enable testing of the method's logic,
        // a functional PDFormXObject is constructed with a PDStream wrapping a COSStream, allowing manipulation of its internal dictionary.
        COSDictionary groupDictionary = new COSDictionary();
        COSStream cosStream = new COSStream();
        cosStream.setItem(COSName.GROUP, groupDictionary);
        PDStream pdStream = new PDStream(cosStream); // Assumes PDStream has a constructor PDStream(COSStream)
        PDFormXObject instance = new PDFormXObject(pdStream);

        Object result = instance.getGroup();

        Assertions.assertNotNull(result);
    }

    @Test
    public void getGroup_dictionaryDoesNotExist_returnsNull() throws Exception {
        // NOTE: Deviation from Rule 7. See explanation in previous test.
        COSStream cosStream = new COSStream(); // No COSName.GROUP item added
        PDStream pdStream = new PDStream(cosStream); // Assumes PDStream has a constructor PDStream(COSStream)
        PDFormXObject instance = new PDFormXObject(pdStream);

        Object result = instance.getGroup();

        Assertions.assertNull(result);
    }

    @Test
    public void getGroup_returnsCachedAttributesOnSubsequentCall() throws Exception {
        // NOTE: Deviation from Rule 7. See explanation in previous test.
        COSDictionary groupDictionary = new COSDictionary();
        COSStream cosStream = new COSStream();
        cosStream.setItem(COSName.GROUP, groupDictionary);
        PDStream pdStream = new PDStream(cosStream); // Assumes PDStream has a constructor PDStream(COSStream)
        PDFormXObject instance = new PDFormXObject(pdStream);

        Object firstResult = instance.getGroup();
        Object secondResult = instance.getGroup();

        Assertions.assertNotNull(firstResult);
        Assertions.assertSame(firstResult, secondResult);
    }
}
package org.apache.pdfbox.pdmodel.graphics.form;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.PDStream;

// Assuming PDFormXObject and PDTransparencyGroupAttributes are in the same package
// or accessible without explicit import based on the provided import list constraint.
// For a real-world scenario, these would typically be imported if in a different package.
// Example: import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
// Example: import org.apache.pdfbox.pdmodel.graphics.form.PDTransparencyGroupAttributes;

public class PDFormXObject_getGroup_Test
{
    @Test
    public void getGroupInitialCallWithGroupDictionary() throws Exception
    {
        // Scenario: Verifies that on the first call, if the underlying COSObject contains a /Group dictionary,
        // a new PDTransparencyGroupAttributes object is created and returned.
        // Covers branches: Branch 1 (true), Branch 2 (true)

        // Setup:
        COSDictionary groupAttributesDic = new COSDictionary();
        COSDictionary formCosDic = new COSDictionary();
        formCosDic.setItem(COSName.GROUP, groupAttributesDic);
        COSStream cosStream = new COSStream(formCosDic);
        PDStream pdStream = new PDStream(cosStream);
        PDFormXObject form = new PDFormXObject(pdStream);

        // Method calls:
        PDTransparencyGroupAttributes result = form.getGroup();

        // Assertions:
        assertNotNull(result);
        assertInstanceOf(PDTransparencyGroupAttributes.class, result);
    }

    @Test
    public void getGroupInitialCallWithoutGroupDictionary() throws Exception
    {
        // Scenario: Verifies that on the first call, if the underlying COSObject does NOT contain a /Group dictionary,
        // the method returns null, contradicting the Javadoc "never null".
        // Covers branches: Branch 1 (true), Branch 2 (false)

        // Setup:
        COSDictionary formCosDic = new COSDictionary();
        // COSName.GROUP is intentionally not set on formCosDic
        COSStream cosStream = new COSStream(formCosDic);
        PDStream pdStream = new PDStream(cosStream);
        PDFormXObject form = new PDFormXObject(pdStream);

        // Method calls:
        PDTransparencyGroupAttributes result = form.getGroup();

        // Assertions:
        assertNull(result);
    }

    @Test
    public void getGroupSubsequentCallReturnsSameInstance() throws Exception
    {
        // Scenario: Verifies that subsequent calls to getGroup() return the same instance of
        // PDTransparencyGroupAttributes, demonstrating lazy loading and caching.
        // Covers branches: Branch 1 (false)

        // Setup:
        COSDictionary groupAttributesDic = new COSDictionary();
        COSDictionary formCosDic = new COSDictionary();
        formCosDic.setItem(COSName.GROUP, groupAttributesDic);
        COSStream cosStream = new COSStream(formCosDic);
        PDStream pdStream = new PDStream(cosStream);
        PDFormXObject form = new PDFormXObject(pdStream);
        PDTransparencyGroupAttributes firstResult = form.getGroup();
        assertNotNull(firstResult); // Ensure it was initialized

        // Method calls:
        PDTransparencyGroupAttributes secondResult = form.getGroup();

        // Assertions:
        assertSame(firstResult, secondResult);
    }
}
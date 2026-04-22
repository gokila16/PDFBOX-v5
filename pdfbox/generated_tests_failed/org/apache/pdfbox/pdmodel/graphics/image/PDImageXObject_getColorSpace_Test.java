package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;

public class PDImageXObject_getColorSpace_Test {

    // The TestablePDImageXObject class has been removed because PDImageXObject is a final class
    // and cannot be inherited. All tests will now use actual PDImageXObject instances and
    // manipulate their underlying COS objects and associated PDDocument/PDResources to simulate
    // different scenarios. Direct access to private fields like 'colorSpace' and 'resources'
    // is no longer possible and has been removed from assertions.

    /**
     * A custom ResourceCache implementation to capture interactions and simulate cache hits/misses.
     */
    private static class TestResourceCache extends ResourceCache {
        private PDColorSpace cachedColorSpaceToReturn = null;
        private COSObject putKey = null;
        private PDColorSpace putValue = null;
        private int putCallCount = 0;

        /**
         * Constructor for TestResourceCache.
         *
         * @param document The PDDocument associated with this cache.
         */
        public TestResourceCache(PDDocument document) {
            super(document);
        }

        public void setCachedColorSpaceToReturn(PDColorSpace cs) {
            this.cachedColorSpaceToReturn = cs;
        }

        @Override
        public PDColorSpace getColorSpace(COSObject indirect) {
            return cachedColorSpaceToReturn;
        }

        @Override
        public void put(COSObject indirect, PDColorSpace colorSpace) {
            this.putKey = indirect;
            this.putValue = colorSpace;
            this.putCallCount++;
        }

        public COSObject getPutKey() {
            return putKey;
        }

        public PDColorSpace getPutValue() {
            return putValue;
        }

        public int getPutCallCount() {
            return putCallCount;
        }
    }

    // The test 'colorSpaceAlreadySetReturnsCachedInstance' has been removed.
    // It relied on direct access to the private 'colorSpace' field of PDImageXObject,
    // which is not allowed due to PDImageXObject being final and the constraint
    // against accessing private fields.

    @Test
    public void noColorSpaceEntryNotStencilThrowsIOException() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        COSStream stream = new COSStream(document.getDocument());
        // No /ColorSpace entry in the dictionary.
        // No /ImageMask entry, so isStencil() will return false by default.
        PDImageXObject imageXObject = new PDImageXObject(document, stream);

        // Method calls & Assertions:
        IOException thrown = Assertions.assertThrows(IOException.class, () -> imageXObject.getColorSpace());

        Assertions.assertTrue(thrown.getMessage().contains("could not determine color space"));
        // Cannot assert initJPXValues() was called as it's a protected method and we cannot extend PDImageXObject.
        document.close(); // Clean up document
    }

    @Test
    public void noColorSpaceEntryIsStencilSetsDeviceGray() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        COSStream stream = new COSStream(document.getDocument());
        // Set /ImageMask to true in the stream's dictionary to make isStencil() return true.
        stream.setItem(COSName.IMAGEMASK, COSBoolean.TRUE);
        // No /ColorSpace entry in the dictionary.
        PDImageXObject imageXObject = new PDImageXObject(document, stream);

        // Method calls:
        PDColorSpace actualColorSpace = imageXObject.getColorSpace();

        // Assertions:
        Assertions.assertSame(PDDeviceGray.INSTANCE, actualColorSpace);
        // Cannot verify imageXObject.colorSpace directly due to private access.
        document.close(); // Clean up document
    }

    @Test
    public void colorSpaceFromNonCOSObjectEntry() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        COSStream stream = new COSStream(document.getDocument());
        COSArray cosArray = new COSArray();
        cosArray.add(COSName.DEVICERGB);
        stream.setItem(COSName.COLORSPACE, cosArray); // Simulate getCOSObject().getItem(...) returning cosArray.

        PDImageXObject imageXObject = new PDImageXObject(document, stream);
        // PDResources is implicitly available via the PDDocument.
        // By default, PDDocument's ResourceCache is null.

        // PDColorSpace.create(cosArray, resources) will return PDDeviceRGB.INSTANCE for COSName.DEVICERGB
        PDColorSpace expectedColorSpace = PDColorSpace.create(cosArray, document.getResources(), false);

        // Method calls:
        PDColorSpace actualColorSpace = imageXObject.getColorSpace();

        // Assertions:
        Assertions.assertSame(expectedColorSpace, actualColorSpace);
        // Cannot verify imageXObject.colorSpace directly due to private access.
        // Verify that the object returned by resources.getResourceCache()'s put method was NOT called.
        // Since document.getResources().getResourceCache() is null, put cannot be called.
        Assertions.assertNull(document.getResources().getResourceCache());
        document.close(); // Clean up document
    }

    @Test
    public void colorSpaceFromCOSObjectEntryNoResourceCache() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        COSStream stream = new COSStream(document.getDocument());
        COSDictionary colorSpaceDict = new COSDictionary();
        colorSpaceDict.setItem(COSName.N, COSName.DEVICERGB); // Example for a dictionary-based color space
        COSObject cosObject = new COSObject(colorSpaceDict);
        stream.setItem(COSName.COLORSPACE, cosObject); // Simulate getCOSObject().getItem(...) returning cosObject.

        PDImageXObject imageXObject = new PDImageXObject(document, stream);
        // PDResources is implicitly available via the PDDocument.
        // By default, PDDocument's ResourceCache is null.

        // PDColorSpace.create(cosObject, resources) will return PDDeviceRGB.INSTANCE for this setup.
        PDColorSpace expectedColorSpace = PDColorSpace.create(cosObject, document.getResources(), false);

        // Method calls:
        PDColorSpace actualColorSpace = imageXObject.getColorSpace();

        // Assertions:
        Assertions.assertSame(expectedColorSpace, actualColorSpace);
        // Cannot verify imageXObject.colorSpace directly due to private access.
        // Verify that the object returned by resources.getResourceCache()'s put method was NOT called.
        // Since document.getResources().getResourceCache() is null, put cannot be called.
        Assertions.assertNull(document.getResources().getResourceCache());
        document.close(); // Clean up document
    }

    @Test
    public void colorSpaceFromCacheHitReturnsCachedInstance() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        COSStream stream = new COSStream(document.getDocument());
        COSDictionary colorSpaceDict = new COSDictionary();
        colorSpaceDict.setItem(COSName.N, COSName.DEVICERGB);
        COSObject cosObject = new COSObject(colorSpaceDict);
        stream.setItem(COSName.COLORSPACE, cosObject);

        TestResourceCache testCache = new TestResourceCache(document);
        PDColorSpace cachedColorSpace = PDColorSpace.create(COSName.DEVICEGRAY, (PDResources) null, false); // A specific PDColorSpace instance
        testCache.setCachedColorSpaceToReturn(cachedColorSpace); // Simulate cache hit
        document.setResourceCache(testCache); // Set the custom cache on the document

        PDImageXObject imageXObject = new PDImageXObject(document, stream);

        // Method calls:
        PDColorSpace actualColorSpace = imageXObject.getColorSpace();

        // Assertions:
        Assertions.assertSame(cachedColorSpace, actualColorSpace);
        // Cannot verify imageXObject.colorSpace directly due to private access.
        // Verify that PDColorSpace.create was NOT called. (Implicit, as cache hit returns early)
        // Verify that the object returned by resources.getResourceCache()'s put method was NOT called.
        Assertions.assertEquals(0, testCache.getPutCallCount());
        document.close(); // Clean up document
    }

    @Test
    public void colorSpaceFromCacheMissCreatesAndPutsToCache() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        COSStream stream = new COSStream(document.getDocument());
        COSDictionary colorSpaceDict = new COSDictionary();
        colorSpaceDict.setItem(COSName.N, COSName.DEVICERGB);
        COSObject cosObject = new COSObject(colorSpaceDict);
        stream.setItem(COSName.COLORSPACE, cosObject);

        TestResourceCache testCache = new TestResourceCache(document);
        testCache.setCachedColorSpaceToReturn(null); // Simulate cache miss
        document.setResourceCache(testCache); // Set the custom cache on the document

        PDImageXObject imageXObject = new PDImageXObject(document, stream);

        // PDColorSpace.create(cosObject, resources) will return PDDeviceRGB.INSTANCE for this setup.
        PDColorSpace createdColorSpace = PDColorSpace.create(cosObject, document.getResources(), false); // This is what PDColorSpace.create would return

        // Method calls:
        PDColorSpace actualColorSpace = imageXObject.getColorSpace();

        // Assertions:
        Assertions.assertSame(createdColorSpace, actualColorSpace);
        // Cannot verify imageXObject.colorSpace directly due to private access.
        // Verify that the object returned by resources.getResourceCache()'s put(cosObject, createdColorSpace) was called exactly once.
        Assertions.assertEquals(1, testCache.getPutCallCount());
        Assertions.assertSame(cosObject, testCache.getPutKey());
        Assertions.assertSame(createdColorSpace, testCache.getPutValue());
        document.close(); // Clean up document
    }

    @Test
    public void colorSpaceFromCacheMissCreateFailsThrowsIOException() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        COSStream stream = new COSStream(document.getDocument());
        // Create a COSObject that will cause PDColorSpace.create to fail (e.g., an empty dictionary)
        COSDictionary invalidColorSpaceDict = new COSDictionary();
        COSObject cosObject = new COSObject(invalidColorSpaceDict); // This will likely cause PDColorSpace.create to throw IOException
        stream.setItem(COSName.COLORSPACE, cosObject);

        TestResourceCache testCache = new TestResourceCache(document);
        testCache.setCachedColorSpaceToReturn(null); // Simulate cache miss
        document.setResourceCache(testCache); // Set the custom cache on the document

        PDImageXObject imageXObject = new PDImageXObject(document, stream);

        // Method calls:
        IOException thrown = Assertions.assertThrows(IOException.class, () -> imageXObject.getColorSpace());

        // Assertions:
        Assertions.assertTrue(thrown.getMessage().contains("could not determine color space"));
        // If PDColorSpace.create throws an exception, the assignment to colorSpace and the put to cache
        // will not happen. Thus, put should not be called.
        Assertions.assertEquals(0, testCache.getPutCallCount(), "Cache put should not be called if PDColorSpace.create fails");
        // Cannot verify imageXObject.colorSpace remains null directly due to private access.
        document.close(); // Clean up document
    }
}
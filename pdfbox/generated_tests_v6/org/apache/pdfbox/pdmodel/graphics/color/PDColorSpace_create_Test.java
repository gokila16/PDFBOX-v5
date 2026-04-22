import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.MissingResourceException;
import org.apache.pdfbox.pdmodel.PDResources;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PDColorSpace_create_Test {

    @Test
    void testCreateWithValidCOSName() throws IOException {
        COSBase colorSpace = new COSName("DeviceRGB");
        PDResources resources = new PDResources();
        boolean wasDefault = false;
        PDColorSpace result = PDColorSpace.create(colorSpace, resources, wasDefault);
        assertNotNull(result);
        assertTrue(result instanceof PDDeviceRGB);
    }

    @Test
    void testCreateWithMissingResourceException() throws Exception {
        COSBase colorSpace = new COSName("NonExistentColorSpace");
        PDResources resources = new PDResources();
        boolean wasDefault = false;
        assertThrows(MissingResourceException.class, () -> PDColorSpace.create(colorSpace, resources, wasDefault));
    }

    @Test
    void testCreateWithEmptyCOSArray() throws Exception {
        COSBase colorSpace = new COSArray();
        PDResources resources = new PDResources();
        boolean wasDefault = false;
        assertThrows(IOException.class, () -> PDColorSpace.create(colorSpace, resources, wasDefault));
    }
}
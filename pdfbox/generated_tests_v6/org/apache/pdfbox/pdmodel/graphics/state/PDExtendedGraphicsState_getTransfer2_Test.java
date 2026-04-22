import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PDExtendedGraphicsState_getTransfer2_Test {

    @Test
    void testGetTransfer2ReturnsCOSArrayWithFourFunctions() throws Exception {
        COSArray cosArray = new COSArray();
        cosArray.add(new COSName("Function1"));
        cosArray.add(new COSName("Function2"));
        cosArray.add(new COSName("Function3"));
        cosArray.add(new COSName("Function4"));
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.TR2, cosArray);
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        instance.dict = dict; // Assuming dict is accessible for testing
        assertEquals(cosArray, instance.getTransfer2());
    }

    @Test
    void testGetTransfer2ReturnsNullForCOSArrayWithInvalidSize() throws Exception {
        COSArray cosArray = new COSArray();
        cosArray.add(new COSName("Function1"));
        cosArray.add(new COSName("Function2"));
        cosArray.add(new COSName("Function3"));
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.TR2, cosArray);
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        instance.dict = dict; // Assuming dict is accessible for testing
        assertNull(instance.getTransfer2());
    }

    @Test
    void testGetTransfer2ReturnsCOSBaseWhenNotArray() throws Exception {
        COSBase nonArrayBase = new COSName("NotAnArray");
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.TR2, nonArrayBase);
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        instance.dict = dict; // Assuming dict is accessible for testing
        assertEquals(nonArrayBase, instance.getTransfer2());
    }
}
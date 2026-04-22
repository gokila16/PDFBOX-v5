import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PDExtendedGraphicsState_getTransfer_Test {

    @Test
    void getTransferReturnsValidFunctionWhenSingleFunctionPresent() throws Exception {
        COSDictionary dict = new COSDictionary();
        COSBase transferFunction = new COSName("Identity");
        dict.setItem(COSName.TR, transferFunction);
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        Assertions.assertEquals(transferFunction, instance.getTransfer());
    }

    @Test
    void getTransferReturnsArrayWhenFourFunctionsPresent() throws Exception {
        COSDictionary dict = new COSDictionary();
        COSArray transferFunctions = new COSArray();
        transferFunctions.add(new COSName("Function1"));
        transferFunctions.add(new COSName("Function2"));
        transferFunctions.add(new COSName("Function3"));
        transferFunctions.add(new COSName("Function4"));
        dict.setItem(COSName.TR, transferFunctions);
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        Assertions.assertEquals(transferFunctions, instance.getTransfer());
    }

    @Test
    void getTransferReturnsNullWhenInvalidArraySize() throws Exception {
        COSDictionary dict = new COSDictionary();
        COSArray invalidTransferFunctions = new COSArray();
        invalidTransferFunctions.add(new COSName("Function1"));
        invalidTransferFunctions.add(new COSName("Function2"));
        dict.setItem(COSName.TR, invalidTransferFunctions);
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        Assertions.assertNull(instance.getTransfer());
    }
}
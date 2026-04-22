import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.net.URISyntaxException;

public class PDTargetDirectory_setPageNumber_Test {

    private class PDTargetDirectory {
        private COSDictionary dict = new COSDictionary();

        public void setPageNumber(int pageNumber) {
            if (pageNumber < 0) {
                dict.removeItem(COSName.P);
            } else {
                dict.setInt(COSName.P, pageNumber);
            }
        }

        public COSDictionary getDict() {
            return dict;
        }
    }

    @Test
    public void setPageNumber_validInput() throws Exception {
        PDTargetDirectory instance = new PDTargetDirectory();
        int pageNumber = 0;
        instance.setPageNumber(pageNumber);
        Assertions.assertEquals(pageNumber, instance.getDict().getInt(COSName.P));
    }

    @Test
    public void setPageNumber_negativeInput() throws Exception {
        PDTargetDirectory instance = new PDTargetDirectory();
        int pageNumber = -1;
        instance.setPageNumber(pageNumber);
        Assertions.assertFalse(instance.getDict().containsKey(COSName.P));
    }

    @Test
    public void setPageNumber_zeroInput() throws Exception {
        PDTargetDirectory instance = new PDTargetDirectory();
        int pageNumber = 0;
        instance.setPageNumber(pageNumber);
        Assertions.assertEquals(pageNumber, instance.getDict().getInt(COSName.P));
    }
}
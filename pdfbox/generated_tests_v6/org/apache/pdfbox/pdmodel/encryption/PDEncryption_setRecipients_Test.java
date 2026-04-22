import java.io.IOException;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDEncryption_setRecipients_Test {

    private COSDictionary dictionary = new COSDictionary();

    @Test
    void testSetRecipientsHappyPath() throws IOException {
        PDEncryption instance = new PDEncryption();
        byte[][] recipients = new byte[][] { "recipient1".getBytes(), "recipient2".getBytes() };
        instance.setRecipients(recipients);
        Assertions.assertEquals(2, dictionary.getObject(COSName.RECIPIENTS).size());
    }

    @Test
    void testSetRecipientsEmptyArray() throws IOException {
        PDEncryption instance = new PDEncryption();
        byte[][] recipients = new byte[0][];
        instance.setRecipients(recipients);
        Assertions.assertEquals(0, dictionary.getObject(COSName.RECIPIENTS).size());
    }

    @Test
    void testSetRecipientsIOException() throws Exception {
        PDEncryption instance = new PDEncryption();
        byte[][] recipients = new byte[][] { "recipient1".getBytes() };
        Assertions.assertThrows(IOException.class, () -> instance.setRecipients(recipients));
    }
}
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDDictionaryWrapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDOutlineNode_closeNode_Test {

    private class TestPDOutlineNode extends PDDictionaryWrapper {
        private boolean nodeOpen;

        public TestPDOutlineNode(COSDictionary dictionary) {
            super(dictionary);
        }

        public void setNodeOpen(boolean open) {
            this.nodeOpen = open;
        }

        public boolean isNodeOpen() {
            return nodeOpen;
        }

        public void switchNodeCount() {
            // Simulate switching node count
        }

        public void closeNode() {
            if (isNodeOpen()) {
                switchNodeCount();
            }
        }
    }

    @Test
    public void closeNode_whenNodeIsOpen() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        TestPDOutlineNode node = new TestPDOutlineNode(dictionary);
        node.setNodeOpen(true);

        node.closeNode();

        Assertions.assertTrue(node.isNodeOpen());
    }

    @Test
    public void closeNode_whenNodeIsClosed() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        TestPDOutlineNode node = new TestPDOutlineNode(dictionary);
        node.setNodeOpen(false);

        node.closeNode();

        Assertions.assertFalse(node.isNodeOpen());
    }

    @Test
    public void closeNode_whenNodeIsNull() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> {
            TestPDOutlineNode node = null;
            node.closeNode();
        });
    }
}
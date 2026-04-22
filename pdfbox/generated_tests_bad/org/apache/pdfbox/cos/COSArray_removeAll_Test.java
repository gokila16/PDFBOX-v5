import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
// import org.apache.pdfbox.pdmodel.common.COSObjectable; // Not directly used in method signature or required for COSBase/COSArray
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Necessary PDFBox imports for the test to compile and run
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSUpdateInfo;
import org.apache.pdfbox.cos.COSInteger; // Used to create concrete COSBase objects for testing

// Custom implementation of COSUpdateInfo to track calls
// This class is placed here because it's a test-specific utility
// and not part of the production code.
class TestCOSUpdateInfo implements COSUpdateInfo {
    private boolean updated = false;

    @Override
    public void update() {
        this.updated = true;
    }

    @Override
    public COSUpdateInfo getUpdateState() {
        return this;
    }

    public boolean isUpdated() {
        return updated;
    }

    public void reset()
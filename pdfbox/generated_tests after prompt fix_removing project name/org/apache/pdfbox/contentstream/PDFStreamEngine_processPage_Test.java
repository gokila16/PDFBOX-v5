import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDPage;

// Custom Testable classes to control behavior and track calls without a mocking framework
class TestablePDPage extends PDPage {
    private boolean hasContentsResult = false;
    public boolean hasContentsCalled = false;

    public void setHasContentsResult(boolean result) {
        this.hasContentsResult = result;
    }

    @Override
    public boolean hasContents() { // FIX 1: Removed 'throws IOException' as PDPage.hasContents() does not declare it.
        hasContentsCalled = true;
        return hasContentsResult;
    }
}

// The original error "reached end of file while parsing" at line [33,17]
// indicated that the TestablePDFTextStripper class was incomplete, missing closing braces.
// Additionally, to properly test PDFStreamEngine.processPage, this testable class
// should extend PDFStreamEngine, not PDFTextStripper, as PDFStreamEngine is the class
// containing the method under test and its protected methods initPage/processStream.
class TestablePDFStreamEngine extends PDFStreamEngine {
    public boolean initPageCalled = false;
    public boolean processStreamCalled
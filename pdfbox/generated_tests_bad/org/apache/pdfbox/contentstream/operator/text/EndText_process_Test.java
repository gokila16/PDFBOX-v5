package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Assuming EndText is in the same package as the test class, so no explicit import is needed for it.
// PDFStreamEngine is a dependency and will be fully qualified as per Hard Rule 4.
class EndText_process_Test {

    @Test
    void processThrowsNullPointerExceptionWhenContextIsNull() throws Exception {
        // Setup:
        // Rule 15: Use the exact construction code from the plan setup section verbatim.
        // Rule 6: NEVER pass bare null to an overloaded method — cast it as specified in the plan.
        // The error "cannot find symbol: class EndText" indicates that the compiler cannot locate the EndText class.
        // Even if it's in the same package, explicitly using the fully qualified name can resolve this.
        org.apache.pdfbox.contentstream.operator.text.EndText instance = new org.apache.pdfbox.contentstream.operator.text.EndText((org.apache.pdfbox.contentstream.PDFStreamEngine) null);
        Operator operator = Operator.getOperator("test");
        List arguments = new ArrayList<>();

        // Method calls & Assertions:
        // Rule 3: Implement EXACTLY the test methods listed in the plan — same names, same method calls, same assertions.
        assertThrows(NullPointerException.class, () -> instance.process(operator, arguments));
    }
}
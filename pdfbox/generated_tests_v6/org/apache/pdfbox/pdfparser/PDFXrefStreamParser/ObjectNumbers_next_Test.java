package org.apache.pdfbox.pdfparser.PDFXrefStreamParser;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ObjectNumbers_next_Test {

    private final Long[] start = {1L, 5L};
    private final Long[] end = {3L, 7L};
    private final Receiver receiver = new Receiver(start, end); // Assuming Receiver is the class containing the next() method

    @Test
    void happyPathNext() throws Exception {
        Long firstValue = receiver.next();
        Long secondValue = receiver.next();
        Long thirdValue = receiver.next();
        Long fourthValue = receiver.next();
        Long fifthValue = receiver.next();
        Long sixthValue = receiver.next();
        Long seventhValue = receiver.next();

        Assertions.assertEquals(1L, firstValue);
        Assertions.assertEquals(2L, secondValue);
        Assertions.assertEquals(3L, thirdValue);
        Assertions.assertEquals(5L, fourthValue);
        Assertions.assertEquals(6L, fifthValue);
        Assertions.assertEquals(7L, sixthValue);
    }

    @Test
    void edgeCaseNext() throws Exception {
        Long firstValue = receiver.next();
        Long secondValue = receiver.next();
        Long thirdValue = receiver.next();
        Long fourthValue = receiver.next();
        Long fifthValue = receiver.next();
        Long sixthValue = receiver.next();

        Assertions.assertEquals(1L, firstValue);
        Assertions.assertEquals(2L, secondValue);
        Assertions.assertEquals(3L, thirdValue);
        Assertions.assertEquals(5L, fourthValue);
        Assertions.assertEquals(6L, fifthValue);
        Assertions.assertEquals(7L, sixthValue);
    }

    @Test
    void exceptionNext() throws Exception {
        receiver.next(); // Call until the end
        Assertions.assertThrows(NoSuchElementException.class, () -> receiver.next()); // This call should throw the exception
    }
}
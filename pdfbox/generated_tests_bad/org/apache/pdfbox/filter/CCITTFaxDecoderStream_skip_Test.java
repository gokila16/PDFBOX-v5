import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test; // Required for JUnit 5 test methods

public class CCITTFaxDecoderStream_skip_Test {

    // Custom functional interface to allow tests to define the behavior of fetch()
    @FunctionalInterface
    private interface FetchAction {
        void execute() throws IOException;
    }

    // A testable class that mimics the relevant parts of CCITTFaxDecoderStream
    // to allow manipulation of its internal state for testing the skip method.
    private static class TestableCCITTFaxDecoderStream {
        // These fields are made public for direct manipulation as specified in the test plan setup.
        public long decodedLength;
        public long decodedPos;

        private FetchAction fetchAction;

        public TestableCCITTFaxDecoderStream() {
            // Default no-op fetch action if not explicitly set by a test.
            this.fetchAction = () -> {};
        }

        // Method to set a custom behavior for the fetch() method.
        public void setFetchAction(FetchAction action) {
            this.fetchAction = action;
        }

        // The fetch method that the skip() method calls.
        // It executes the custom action defined by the test.
        protected void fetch() throws IOException {
            if (fetchAction != null) {
                fetchAction.execute();
            }
        }

        // The method under test, copied verbatim from the plan.
        public long skip(long n) throws IOException {
            if (decodedLength < 0) {
                return -1;
            }

            if (decodedPos >= decodedLength) {
                fetch();

                if (decodedLength < 0) {
                    return -1;
                }
            }

            // The cast to int is part of the provided implementation.
            // This implies that the maximum number of bytes skipped in a single call
            // is limited by Integer.MAX_VALUE, even if 'n' is a long.
            int skipped = (int) Math.min(decodedLength - decodedPos, n);
            decodedPos += skipped;

            return skipped;
        }
    }

    @Test
    void initialDecodedLengthIsNegative() throws IOException {
        // Setup: Receiver's decodedLength is -1. Receiver's decodedPos is 0.
        TestableCCITTFaxDecoderStream receiver = new TestableCCITTFaxDecoderStream();
        receiver.decodedLength = -1;
        receiver.decodedPos = 0;

        // Method calls: long n = 10L; long result = receiver.skip(n);
        long n = 10L;
        long result = receiver.skip(n);

        // Assertions: org.junit.jupiter.api.Assertions.assertEquals(-1L, result);
        Assertions.assertEquals(-1L, result);
    }

    @Test
    void skipWhenDecodedPosLessThanDecodedLengthAndNIsSmaller() throws IOException {
        // Setup: Receiver's decodedLength is 100. Receiver's decodedPos is 50.
        TestableCCITTFaxDecoderStream receiver = new TestableCCITTFaxDecoderStream();
        receiver.decodedLength = 100;
        receiver.decodedPos = 50;

        // Method calls: long n = 20L; long result = receiver.skip(n);
        long n = 20L;
        long result = receiver.skip(n);

        // Assertions: org.junit.jupiter.api.Assertions.assertEquals(20L, result);
        Assertions.assertEquals(20L, result);
    }

    @Test
    void skipWhenDecodedPosLessThanDecodedLengthAndNIsLarger() throws IOException {
        // Setup: Receiver's decodedLength is 100. Receiver's decodedPos is 80.
        TestableCCITTFaxDecoderStream receiver = new TestableCCITTFaxDecoderStream();
        receiver.decodedLength = 100;
        receiver.decodedPos = 80;

        // Method calls: long n = 50L; long result = receiver.skip(n);
        long n = 50L;
        long result = receiver.skip(n);

        // Assertions: org.junit.jupiter.api.Assertions.assertEquals(20L, result);
        Assertions.assertEquals(20L, result);
    }

    @Test
    void skipWhenFetchMakesDecodedLengthNegative() throws IOException {
        // Setup: Receiver's decodedLength is 100. Receiver's decodedPos is 100.
        // `fetch()` is called and *conceptually* sets `decodedLength` to -1.
        TestableCCITTFaxDecoderStream receiver = new TestableCCITTFaxDecoderStream();
        receiver.decodedLength = 100;
        receiver.decodedPos = 100;
        receiver.setFetchAction(() -> {
            receiver.decodedLength = -1;
        });

        // Method calls: long n = 10L; long result = receiver.skip(n);
        long n = 10L;
        long result = receiver.skip(n);

        // Assertions: org.junit.jupiter.api.Assertions.assertEquals(-1L, result);
        Assertions.assertEquals(-1L, result);
    }

    @Test
    void skipWhenFetchProvidesNewDataAndNIsSmaller() throws IOException {
        // Setup: Receiver's decodedLength is 100. Receiver's decodedPos is 100.
        // `fetch()` is called and *conceptually* sets `decodedLength` to 50 and `decodedPos` to 0.
        TestableCCITTFaxDecoderStream receiver = new TestableCCITTFaxDecoderStream();
        receiver.decodedLength = 100;
        receiver.decodedPos = 100;
        receiver.setFetchAction(() -> {
            receiver.decodedLength = 50;
            receiver.decodedPos = 0;
        });

        // Method calls: long n = 20L; long result = receiver.skip(n);
        long n = 20L;
        long result = receiver.skip(n);

        // Assertions: org.junit.jupiter.api.Assertions.assertEquals(20L, result);
        Assertions.assertEquals(20L, result);
    }

    @Test
    void skipWhenFetchProvidesNewDataAndNIsLarger() throws IOException {
        // Scenario: When `decodedPos` is at or beyond `decodedLength`, `fetch()` is called and provides new data
        // (resetting `decodedPos` to 0 and setting `decodedLength` to a positive value),
        // and `n` is larger than the new remaining bytes, `skip` should return the number of new remaining bytes.
        // Setup: Receiver's `decodedLength` is 100. Receiver's `decodedPos` is 100.
        // `fetch()` is called and *conceptually* sets `decodedLength` to 50 and `decodedPos` to 0.
        TestableCCITTFaxDecoderStream receiver = new TestableCCITTFaxDecoderStream();
        receiver.decodedLength = 100;
        receiver.decodedPos = 100;
        receiver.setFetchAction(() -> {
            receiver.decodedLength = 50;
            receiver.decodedPos = 0;
        });

        // Method calls: long n = 100L; long result = receiver.skip(n);
        long n = 100L; // n is larger than the new decodedLength (50)
        long result = receiver.skip(n);

        // Assertions: org.junit.jupiter.api.Assertions.assertEquals(50L, result);
        Assertions.assertEquals(50L, result);
    }
}
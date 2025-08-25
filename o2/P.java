package O2;

public class p extends RuntimeException {
    public p() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}


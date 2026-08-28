package Tests;

import main.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class EncryptionEngineTest {

    @Test
    public void testEncrypt() {
        // Arrange / set-up
        Validator validator = new Validator(null);
        EncryptionEngine e = new EncryptionEngine(null);
        e.setEncryptionKey(3);

        assertEquals("DEF", e.encrypt("ABC"));
        assertEquals("ABC", e.encrypt("XYZ"));

        e.setEncryptionKey(5);
        assertTrue(validator.validateEncryptionKey(String.valueOf(e.getEncryptionKey())));
        assertEquals("YZA", e.decrypt("DEF"));
        assertTrue(validator.validateInputText("SIMON SAIS HELLO"));
        assertEquals("SIMON SAIS HELLO", e.decrypt("XNRTS XFNX MJQQT"));

    }
}

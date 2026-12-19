package persistence.spendings;

import model.Spending;
import model.Spendings;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderSpendingsTest extends JsonSpendingsTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReaderSpendings reader = new JsonReaderSpendings("./data/noSuchFile.json");
        try {
            Spendings sp = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptySpendings() {
        JsonReaderSpendings reader = new JsonReaderSpendings("./data/spendings/testReaderEmptySpendings.json");
        try {
            Spendings sp = reader.read();
            assertEquals(0, sp.getSpendings().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralSpendings() {
        JsonReaderSpendings reader = new JsonReaderSpendings("./data/spendings/testReaderGeneralSpendings.json");
        try {
            Spendings sp = reader.read();
            List<Spending> spendings = sp.getSpendings();
            assertEquals(2, spendings.size());
            checkSpending(0, 300, spendings.get(0));
            checkSpending(200,150, spendings.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
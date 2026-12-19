package persistence.spendings;

import model.Spending;
import model.Spendings;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterSpendingsTest extends JsonSpendingsTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriterSpendings writer = new JsonWriterSpendings("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptySpendings() {
        try {
            Spendings sp = new Spendings();
            assertTrue(sp.getSpendings().isEmpty());
            JsonWriterSpendings writer = new JsonWriterSpendings("./data/spendings/testWriterEmptySpendings.json");
            writer.open();
            writer.write(sp);
            writer.close();

            JsonReaderSpendings reader = new JsonReaderSpendings("./data/spendings/testWriterEmptySpendings.json");
            sp = reader.read();
            assertEquals(0, sp.getSpendings().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralSpendings() {
        try {
            Spendings sp = new Spendings();
            Spending spent200 = new Spending();
            spent200.addAmount(200);
            spent200.setBudget(150);
            Spending spent0 = new Spending();
            spent0.setBudget(300);
            sp.addNewSpending(spent200);
            sp.addNewSpending(spent0);
            JsonWriterSpendings writer = new JsonWriterSpendings("./data/spendings/testWriterGeneralSpendings.json");
            writer.open();
            writer.write(sp);
            writer.close();

            JsonReaderSpendings reader = new JsonReaderSpendings("./data/spendings/testWriterGeneralSpendings.json");
            sp = reader.read();
            List<Spending> spendings = sp.getSpendings();
            assertEquals(2, spendings.size());
            checkSpending(200, 150, spendings.get(0));
            checkSpending(0, 300, spendings.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
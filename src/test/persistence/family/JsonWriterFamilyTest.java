package persistence.family;

import model.Member;
import model.Family;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterFamilyTest extends JsonFamilyTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriterFamily writer = new JsonWriterFamily("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyFamily() {
        try {
            Family f = new Family();
            JsonWriterFamily writer = new JsonWriterFamily("./data/family/testWriterEmptyFamily.json");
            writer.open();
            writer.write(f);
            writer.close();

            JsonReaderFamily reader = new JsonReaderFamily("./data/family/testWriterEmptyFamily.json");
            f = reader.read();
            assertEquals(0, f.getFamilyMembers().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralFamily() {
        try {
            Family f = new Family();
            f.addFamilyMembers(new Member("Anne"));
            f.addFamilyMembers(new Member("John"));
            JsonWriterFamily writer = new JsonWriterFamily("./data/family/testWriterGeneralFamily.json");
            writer.open();
            writer.write(f);
            writer.close();

            JsonReaderFamily reader = new JsonReaderFamily("./data/family/testWriterGeneralFamily.json");
            f = reader.read();
            List<Member> members = f.getFamilyMembers();
            assertEquals(2, members.size());
            checkMember("Anne", members.get(0));
            checkMember("John", members.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
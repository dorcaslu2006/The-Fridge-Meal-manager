package persistence.family;

import model.Member;
import model.Family;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderFamilyTest extends JsonFamilyTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReaderFamily reader = new JsonReaderFamily("./data/noSuchFile.json");
        try {
            Family f = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyFamily() {
        JsonReaderFamily reader = new JsonReaderFamily("./data/family/testReaderEmptyFamily.json");
        try {
            Family f = reader.read();
            assertEquals(0, f.getFamilyMembers().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralFamily() {
        JsonReaderFamily reader = new JsonReaderFamily("./data/family/testReaderGeneralFamily.json");
        try {
            Family f = reader.read();
            List<Member> members = f.getFamilyMembers();
            assertEquals(2, members.size());
            checkMember("John", members.get(0));
            checkMember("Anne", members.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
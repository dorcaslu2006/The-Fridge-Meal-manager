package persistence.family;

import model.Member;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonFamilyTest {
    protected void checkMember(String name, Member member) {
        assertEquals(name, member.getName());
    }
}
